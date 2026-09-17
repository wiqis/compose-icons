# Wiqis Compose Icons

Compose Multiplatform icon packs, forked and republished by **Wiqis**.

This repository currently vendors the **Material Design Icons** pack (7,200+ icons),
generated for Compose Multiplatform. The icon VectorDefinitions live under the
`compose.icons.materialdesignicons` package with the `MaterialDesignIcons` accessor object.

Coordinates: `com.wiqis.compose-icons:materialdesignicons`

## Publishing

Artifacts publish to GitHub Packages:

```
./gradlew :materialdesignicons:publish
```

Requires `GPR_USER` and `GPR_API_KEY` environment variables. Target repo:
`https://maven.pkg.github.com/wiqis/compose-icons`

## License

Icons are from Material Design Icons (Pictogrammers) — see
`materialdesignicons/src/commonMain/resources/material-design-icons-license.txt` and the
repository `LICENSE`.
