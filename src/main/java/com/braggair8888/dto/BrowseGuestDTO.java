package com.braggair8888.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseGuestDTO {

	private Integer ownerId;

	private Integer guestId;

	private Integer guestStatus;
	
	private Integer nextOrPrevious;
}

