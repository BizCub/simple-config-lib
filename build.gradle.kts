multiloader {
    setMREnvironment(mrEnvs.clientOrServerPrefersBoth)
    setCFEnvironment(cfEnvs.both)

    configureLoaders {
        addSourceSet("testmod")

        if (isFabric) {
            addDependency(
                dependency = getFabricApiDep(),
                configuration = "implementation",
                isPublishDepEnabled = true,
                isPublishDepRequired = true
            )
            addDependency(
                dependency = getModMenuDep(),
                configuration = "implementation"
            )
        }
    }
}
