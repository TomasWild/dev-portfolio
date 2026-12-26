package dev.tomaswild.portfolio.data.cv

import dev.tomaswild.portfolio.resources.Res
import io.github.vinceglb.filekit.FileKit
import io.github.vinceglb.filekit.download

interface CvDownloader {
    suspend fun download(fileName: String)
}

class ResourceCvDownloader : CvDownloader {
    override suspend fun download(fileName: String) {
        val bytes = Res.readBytes(path = "files/$fileName")

        FileKit.download(
            bytes = bytes,
            fileName = fileName,
        )
    }
}
