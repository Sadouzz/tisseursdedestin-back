package com.maister.tisseursdedestin.features.accordparental.dto.request;

import com.maister.tisseursdedestin.features.accordparental.data.enums.FormeAccordParental;
import com.maister.tisseursdedestin.features.accordparental.data.enums.StatutAccordParental;

import java.time.LocalDateTime;

public record AccordParentalRequest(
        String nomParent,
        String telephoneParent,
        StatutAccordParental statut,
        FormeAccordParental forme,
        String documentUrl,
        LocalDateTime dateRecueil
) {}
