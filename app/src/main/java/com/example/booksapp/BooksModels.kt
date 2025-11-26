package com.example.booksapp

import android.icu.text.CaseMap
import android.provider.MediaStore

data class BooksResponse(
    val items: List<BookItem>?
)
data class BookItem(
    val id: String,
    val volumeInfo: VolumeInfo
)
data class VolumeInfo(
    val title: String? =null,
    val authors: List<String>? = null,
    val description: String? = null,
    val imageLinks: ImagesLinks? = null
)

data class ImagesLinks(
    val smallThumbnail: String? = null,
    val thumbnails: String? = null
)