package com.koda.kodaticket.repositories;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.koda.kodaticket.config.FileStorageProperties;
import com.koda.kodaticket.repositories.interfaces.FileStorageService;

@Service
public class LocalFileStorageService implements FileStorageService {
  private static final Logger log = LoggerFactory.getLogger(LocalFileStorageService.class);

  private final Path rootDirectory;

  public LocalFileStorageService(FileStorageProperties properties) {
    this.rootDirectory = Path.of(properties.rootDirectory())
        .toAbsolutePath()
        .normalize();
  }

  @Override
  public void initialize() throws IOException {
    Files.createDirectories(rootDirectory);

    if (!Files.isDirectory(rootDirectory)) {
      throw new IOException("Storage location is not a directory");
    }

    Path probe = Files.createTempFile(rootDirectory, ".storage.check", ".tmp");

    Files.delete(probe);

    log.info("Local file storage initialidded");
  }
}
