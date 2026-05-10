package com.zhiren.daliuren.web.rest;

import com.zhiren.daliuren.domain.Stems10;
import com.zhiren.daliuren.repository.Stems10Repository;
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
 * REST controller for managing {@link com.zhiren.daliuren.domain.Stems10}.
 */
@RestController
@RequestMapping("/api/stems-10-s")
@Transactional
public class Stems10Resource {

    private static final Logger LOG = LoggerFactory.getLogger(Stems10Resource.class);

    private static final String ENTITY_NAME = "stems10";

    @Value("${jhipster.clientApp.name:daliuren}")
    private String applicationName;

    private final Stems10Repository stems10Repository;

    public Stems10Resource(Stems10Repository stems10Repository) {
        this.stems10Repository = stems10Repository;
    }

    /**
     * {@code POST  /stems-10-s} : Create a new stems10.
     *
     * @param stems10 the stems10 to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new stems10, or with status {@code 400 (Bad Request)} if the stems10 has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<Stems10> createStems10(@RequestBody Stems10 stems10) throws URISyntaxException {
        LOG.debug("REST request to save Stems10 : {}", stems10);
        if (stems10.getId() != null) {
            throw new BadRequestAlertException("A new stems10 cannot already have an ID", ENTITY_NAME, "idexists");
        }
        stems10 = stems10Repository.save(stems10);
        return ResponseEntity.created(new URI("/api/stems-10-s/" + stems10.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, false, ENTITY_NAME, stems10.getId().toString()))
            .body(stems10);
    }

    /**
     * {@code PUT  /stems-10-s/:id} : Updates an existing stems10.
     *
     * @param id the id of the stems10 to save.
     * @param stems10 the stems10 to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated stems10,
     * or with status {@code 400 (Bad Request)} if the stems10 is not valid,
     * or with status {@code 500 (Internal Server Error)} if the stems10 couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Stems10> updateStems10(@PathVariable(value = "id", required = false) final Long id, @RequestBody Stems10 stems10)
        throws URISyntaxException {
        LOG.debug("REST request to update Stems10 : {}, {}", id, stems10);
        if (stems10.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, stems10.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!stems10Repository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        stems10 = stems10Repository.save(stems10);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, stems10.getId().toString()))
            .body(stems10);
    }

    /**
     * {@code PATCH  /stems-10-s/:id} : Partial updates given fields of an existing stems10, field will ignore if it is null
     *
     * @param id the id of the stems10 to save.
     * @param stems10 the stems10 to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated stems10,
     * or with status {@code 400 (Bad Request)} if the stems10 is not valid,
     * or with status {@code 404 (Not Found)} if the stems10 is not found,
     * or with status {@code 500 (Internal Server Error)} if the stems10 couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<Stems10> partialUpdateStems10(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody Stems10 stems10
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update Stems10 partially : {}, {}", id, stems10);
        if (stems10.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, stems10.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!stems10Repository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<Stems10> result = stems10Repository
            .findById(stems10.getId())
            .map(existingStems10 -> {
                updateIfPresent(existingStems10::setSeqNo, stems10.getSeqNo());
                updateIfPresent(existingStems10::setName, stems10.getName());
                updateIfPresent(existingStems10::setEmolument, stems10.getEmolument());
                updateIfPresent(existingStems10::setLodging, stems10.getLodging());
                updateIfPresent(existingStems10::setFiveElement, stems10.getFiveElement());

                return existingStems10;
            })
            .map(stems10Repository::save);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, stems10.getId().toString())
        );
    }

    /**
     * {@code GET  /stems-10-s} : get all the Stems 10s.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Stems 10s in body.
     */
    @GetMapping("")
    public ResponseEntity<List<Stems10>> getAllStems10s(@org.springdoc.core.annotations.ParameterObject Pageable pageable) {
        LOG.debug("REST request to get a page of Stems10s");
        Page<Stems10> page = stems10Repository.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /stems-10-s/:id} : get the "id" stems10.
     *
     * @param id the id of the stems10 to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the stems10, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Stems10> getStems10(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Stems10 : {}", id);
        Optional<Stems10> stems10 = stems10Repository.findById(id);
        return ResponseUtil.wrapOrNotFound(stems10);
    }

    /**
     * {@code DELETE  /stems-10-s/:id} : delete the "id" stems10.
     *
     * @param id the id of the stems10 to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStems10(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete Stems10 : {}", id);
        stems10Repository.deleteById(id);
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
