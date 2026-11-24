package com.maister.tisseursdedestin.features.accordparental.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ParentSignatureRequest(
        @NotBlank(message = "Le nom complet du parent ou tuteur légal est obligatoire")
        String nomParent,
        String telephoneParent,
        @NotNull(message = "La décision (autoriser ou refuser) est obligatoire")
        Boolean accepte,
        String commentaire
) {}
