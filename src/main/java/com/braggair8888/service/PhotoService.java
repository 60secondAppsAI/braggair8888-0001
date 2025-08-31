package com.braggair8888.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggair8888.domain.Photo;
import com.braggair8888.dto.PhotoDTO;
import com.braggair8888.dto.PhotoSearchDTO;
import com.braggair8888.dto.PhotoPageDTO;
import com.braggair8888.dto.PhotoConvertCriteriaDTO;
import com.braggair8888.service.GenericService;
import com.braggair8888.dto.common.RequestDTO;
import com.braggair8888.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface PhotoService extends GenericService<Photo, Integer> {

	List<Photo> findAll();

	ResultDTO addPhoto(PhotoDTO photoDTO, RequestDTO requestDTO);

	ResultDTO updatePhoto(PhotoDTO photoDTO, RequestDTO requestDTO);

    Page<Photo> getAllPhotos(Pageable pageable);

    Page<Photo> getAllPhotos(Specification<Photo> spec, Pageable pageable);

	ResponseEntity<PhotoPageDTO> getPhotos(PhotoSearchDTO photoSearchDTO);
	
	List<PhotoDTO> convertPhotosToPhotoDTOs(List<Photo> photos, PhotoConvertCriteriaDTO convertCriteria);

	PhotoDTO getPhotoDTOById(Integer photoId);



	
}
