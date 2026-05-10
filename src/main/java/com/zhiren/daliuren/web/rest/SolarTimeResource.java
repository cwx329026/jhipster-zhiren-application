package com.zhiren.daliuren.web.rest;

import com.zhiren.daliuren.domain.SolarTime;
import com.zhiren.daliuren.repository.SolarTimeRepository;
import com.zhiren.daliuren.web.rest.errors.BadRequestAlertException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Consumer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.zhiren.daliuren.domain.SolarTime}.
 */
@RestController
@RequestMapping("/api/solar-times")
@Transactional
public class SolarTimeResource {

    private static final Logger LOG = LoggerFactory.getLogger(SolarTimeResource.class);

    private static final String ENTITY_NAME = "solarTime";

    @Value("${jhipster.clientApp.name:daliuren}")
    private String applicationName;

    private final SolarTimeRepository solarTimeRepository;

    public SolarTimeResource(SolarTimeRepository solarTimeRepository) {
        this.solarTimeRepository = solarTimeRepository;
    }

    /**
     * {@code POST  /solar-times} : Create a new solarTime.
     *
     * @param solarTime the solarTime to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new solarTime, or with status {@code 400 (Bad Request)} if the solarTime has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<SolarTime> createSolarTime(@RequestBody SolarTime solarTime) throws URISyntaxException {
        LOG.debug("REST request to save SolarTime : {}", solarTime);
        if (solarTime.getId() != null) {
            throw new BadRequestAlertException("A new solarTime cannot already have an ID", ENTITY_NAME, "idexists");
        }
        solarTime = solarTimeRepository.save(solarTime);
        return ResponseEntity.created(new URI("/api/solar-times/" + solarTime.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, false, ENTITY_NAME, solarTime.getId().toString()))
            .body(solarTime);
    }

    /**
     * {@code PUT  /solar-times/:id} : Updates an existing solarTime.
     *
     * @param id the id of the solarTime to save.
     * @param solarTime the solarTime to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated solarTime,
     * or with status {@code 400 (Bad Request)} if the solarTime is not valid,
     * or with status {@code 500 (Internal Server Error)} if the solarTime couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<SolarTime> updateSolarTime(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody SolarTime solarTime
    ) throws URISyntaxException {
        LOG.debug("REST request to update SolarTime : {}, {}", id, solarTime);
        if (solarTime.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, solarTime.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!solarTimeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        solarTime = solarTimeRepository.save(solarTime);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, solarTime.getId().toString()))
            .body(solarTime);
    }

    /**
     * {@code PATCH  /solar-times/:id} : Partial updates given fields of an existing solarTime, field will ignore if it is null
     *
     * @param id the id of the solarTime to save.
     * @param solarTime the solarTime to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated solarTime,
     * or with status {@code 400 (Bad Request)} if the solarTime is not valid,
     * or with status {@code 404 (Not Found)} if the solarTime is not found,
     * or with status {@code 500 (Internal Server Error)} if the solarTime couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<SolarTime> partialUpdateSolarTime(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody SolarTime solarTime
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update SolarTime partially : {}, {}", id, solarTime);
        if (solarTime.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, solarTime.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!solarTimeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<SolarTime> result = solarTimeRepository
            .findById(solarTime.getId())
            .map(existingSolarTime -> {
                updateIfPresent(existingSolarTime::setSeqNo, solarTime.getSeqNo());
                updateIfPresent(existingSolarTime::setSolarName, solarTime.getSolarName());
                updateIfPresent(existingSolarTime::setSolarTime, solarTime.getSolarTime());
                updateIfPresent(existingSolarTime::setLunarTime, solarTime.getLunarTime());

                return existingSolarTime;
            })
            .map(solarTimeRepository::save);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, solarTime.getId().toString())
        );
    }

    /**
     * {@code GET  /solar-times} : get all the Solar Times.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Solar Times in body.
     */
    @GetMapping("")
    public ResponseEntity<List<SolarTime>> getAllSolarTimes(@org.springdoc.core.annotations.ParameterObject Pageable pageable) {
        LOG.debug("REST request to get a page of SolarTimes");
        Page<SolarTime> page = solarTimeRepository.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /solar-times/:id} : get the "id" solarTime.
     *
     * @param id the id of the solarTime to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the solarTime, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<SolarTime> getSolarTime(@PathVariable("id") Long id) {
        LOG.debug("REST request to get SolarTime : {}", id);
        Optional<SolarTime> solarTime = solarTimeRepository.findById(id);
        return ResponseUtil.wrapOrNotFound(solarTime);
    }

    /**
     * {@code DELETE  /solar-times/:id} : delete the "id" solarTime.
     *
     * @param id the id of the solarTime to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSolarTime(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete SolarTime : {}", id);
        solarTimeRepository.deleteById(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, false, ENTITY_NAME, id.toString()))
            .build();
    }

    private <T> void updateIfPresent(Consumer<T> setter, T value) {
        if (value != null) {
            setter.accept(value);
        }
    }
}
