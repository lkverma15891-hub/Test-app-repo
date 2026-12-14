# Test App Repository#

This repository contains a small Java console To-Do application and the Harness
root pipeline `test_app_java_delivery_pipeline`, which directly invokes the
reusable delivery child pipelines.

## Build and test locally

Use JDK 25 (the latest LTS release as of 2026-11-27) and Maven:

```shell
mvn -B clean verify
java -jar target/demo.jar
```

The application supports adding, listing, and removing tasks in memory. Tasks
are not persisted after the process exits.

## Harness pipeline

Import `.harness/test_app_java_delivery_pipeline.yaml` into the same Harness
project as these child pipelines:

- `harness_app_build_verify_v2`
- `cicd_app_package_and_publish`
- `cicd_app_containerize`
- `cicd_app_release_tag`
- `cicd_release_promotion_trigger`

The Test App pipeline is the root entrypoint and calls those pipelines directly.
It must not call `app_delivery_orchestrator`, because that would create an
unsupported nested pipeline chain. Configure the GitHub connector and repository
for `Test-app-repo`; update `account.github_app_connector` if your Harness
connector has a different identifier. In the Build and Verify child stage, set
the app connector, repository (`Test-app-repo`), branch, and execution-image
connector. Resolve the other child stages' runtime inputs in Harness as well.

Create GitHub PR/push triggers from **Pipeline Studio → Triggers**; triggers are
separate entities, not part of this pipeline YAML. Recommended settings:

- PR targeting `main`: run Build and Verify only.
- Push to `main`: run Build and Verify, Package and Publish, and Containerize.
- Leave Release Tag and Release Promotion disabled for automatic triggers.

Keep release tagging and promotion disabled unless explicitly approved. To run
promotion, supply `VERSION` and `ENVIRONMENT` and configure the GitOps endpoint,
workflow ID, and `gitops_api_token`.

Before enabling package and container stages, provide a durable artifact handoff
for the JAR. Harness child executions do not share their `/harness` workspaces.
The release-promotion child also needs `VERSION`, `ENVIRONMENT`, a configured
GitOps endpoint/workflow, the `gitops_api_token` secret, and access to its
`scripts/trigger_promote_workflow.sh` script.
