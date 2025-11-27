package team.bytephoria.bytealtshield.infra.config;

import org.jetbrains.annotations.NotNull;
import org.spongepowered.configurate.ConfigurationNode;
import org.spongepowered.configurate.ConfigurationOptions;
import org.spongepowered.configurate.yaml.NodeStyle;
import org.spongepowered.configurate.yaml.YamlConfigurationLoader;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public final class ConfigurationLoader {

    private ConfigurationLoader() {
        throw new UnsupportedOperationException("This class cannot be instantiated.");
    }

    public static <T> @NotNull T loadMappedConfig(
            final @NotNull Path directory,
            final @NotNull String fileName,
            final @NotNull String resourcePath,
            final boolean copyFromResources,
            final @NotNull Class<T> configurationType
    ) throws IOException {

        final Path file = directory.resolve(fileName);

        ensureDirectory(directory);
        ensureFile(file, resourcePath, copyFromResources);

        final YamlConfigurationLoader loader = createLoader(file);
        final ConfigurationNode node = loader.load();

        final T instance = node.get(configurationType);
        if (instance == null) {
            throw new IOException("Failed to map config object: " + fileName);
        }

        return instance;
    }

    public static <T> @NotNull T loadMappedConfig(
            final @NotNull Path directory,
            final @NotNull String fileName,
            final boolean copyFromResources,
            final @NotNull Class<T> configurationType
    ) throws IOException {
        return loadMappedConfig(directory, fileName, fileName, copyFromResources, configurationType);
    }

    public static @NotNull ConfigurationNode loadNodeConfig(
            final @NotNull Path directory,
            final @NotNull String fileName,
            final @NotNull String resourcePath,
            final boolean copyFromResources
    ) throws IOException {

        final Path file = directory.resolve(fileName);

        ensureDirectory(directory);
        ensureFile(file, resourcePath, copyFromResources);

        final YamlConfigurationLoader loader = createLoader(file);
        return loader.load();
    }

    public static @NotNull ConfigurationNode loadNodeConfig(
            final @NotNull Path directory,
            final @NotNull String fileName,
            final boolean copyFromResources
    ) throws IOException {
        return loadNodeConfig(directory, fileName, fileName, copyFromResources);
    }

    public static void ensureDirectory(final @NotNull Path directory) throws IOException {
        if (!Files.exists(directory)) {
            Files.createDirectories(directory);
        }
    }

    public static void ensureFile(
            final @NotNull Path file,
            final @NotNull String resourcePath,
            final boolean copyFromResources
    ) throws IOException {

        if (!Files.exists(file)) {
            if (copyFromResources) {
                copyResource(resourcePath, file);
            } else {
                Files.createFile(file);
            }
        }
    }

    public static void copyResource(
            final @NotNull String resourcePath,
            final @NotNull Path target
    ) throws IOException {

        try (InputStream input = ConfigurationLoader.class.getClassLoader().getResourceAsStream(resourcePath)) {
            if (input == null) {
                throw new IOException("Resource not found: " + resourcePath);
            }

            Files.copy(input, target);
        }
    }

    private static @NotNull YamlConfigurationLoader createLoader(final @NotNull Path file) {
        return YamlConfigurationLoader.builder()
                .indent(2)
                .nodeStyle(NodeStyle.BLOCK)
                .file(file.toFile())
                .defaultOptions(ConfigurationOptions.defaults())
                .build();
    }
}
