package com.andersenlab.easyfin.authorization.data.mapper

import com.andersenlab.easyfin.authorization.data.model.AddressRequest
import com.andersenlab.easyfin.authorization.data.model.DocumentRequest
import com.andersenlab.easyfin.authorization.data.model.PhotoRequest
import com.andersenlab.easyfin.authorization.data.model.RegisterUserRequest
import com.andersenlab.easyfin.core.domain.constant.UserConstants
import com.andersenlab.easyfin.core.domain.model.Photo
import com.andersenlab.easyfin.core.domain.model.User

internal fun mapToUserRequest(
    user: User,
    selfiePhoto: Photo,
    frontPhoto: Photo,
    backPhoto: Photo
): RegisterUserRequest {
    return RegisterUserRequest(
        firstName = user.firstName,
        middleName = user.middleName,
        lastName = user.lastName,
        dateOfBirth = user.dateOfBirth,
        pesel = user.pesel,
        phoneNumber = user.phoneNumber,
        email = user.email,
        addresses = listOf(
            AddressRequest(
                addressType = UserConstants.ADDRESS_TYPE_RESIDENTIAL,
                postcode = user.postcode,
                streetName = user.streetName,
                buildingNumber = user.buildingNumber,
                apartmentNumber = user.apartmentNumber,
                city = user.city
            )
        ),
        documents = listOf(
            DocumentRequest(
                documentType = user.idDocumentType,
                documentNumber = user.documentNumber,
                issuingCountry = user.passportCountry,
                issueDate = user.issueDate,
                expiryDate = user.expiryDate,
                documentPhotos = listOf(
                    backPhoto.toRequest(),
                    frontPhoto.toRequest()
                )
            )
        ),
        photoSelfie = selfiePhoto.toRequest()
    )
}

private fun Photo.toRequest(): PhotoRequest = PhotoRequest(
    url = url,
    photoType = photoType,
    originalFilename = originalFilename,
    contentType = contentType,
    fileSize = fileSize
)
