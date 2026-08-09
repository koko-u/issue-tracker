project_root := justfile_directory()

_default:
    @just --list

# run application
run:
    {{ project_root }}/gradlew bootRun

# format code
fmt:
    @fd --type file --extension java --search-path {{ project_root }} -X google-java-format --replace --aosp
    @djlint {{ project_root }}/src/main/resources/templates --extension peb --profile=nunjucks --reformat --warn
    @echo "Java formatting completed."
