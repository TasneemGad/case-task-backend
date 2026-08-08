package com.LegalCase.LegalCase.modules.lookup.domain;

import com.LegalCase.LegalCase.shared.domain.LookupEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
@Entity
public class City extends LookupEntity {

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "country_id", nullable = false)
	private Country country;
}
