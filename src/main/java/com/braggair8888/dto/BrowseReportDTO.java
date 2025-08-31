package com.braggair8888.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseReportDTO {

	private Integer ownerId;

	private Integer reportId;

	private Integer reportStatus;
	
	private Integer nextOrPrevious;
}

