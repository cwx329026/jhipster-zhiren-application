package com.zhiren.daliuren.web.rest;

import com.zhiren.daliuren.domain.Branches12;
import com.zhiren.daliuren.repository.Branches12Repository;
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
 * REST controller for managing {@link com.zhiren.daliuren.domain.Branches12}.
 */
@RestController
@RequestMapping("/api/branches-12-s")
@Transactional
public class Branches12Resource {

    private static final Logger LOG = LoggerFactory.getLogger(Branches12Resource.class);

    private static final String ENTITY_NAME = "branches12";

    @Value("${jhipster.clientApp.name:daliuren}")
    private String applicationName;

    private final Branches12Repository branches12Repository;

    public Branches12Resource(Branches12Repository branches12Repository) {
        this.branches12Repository = branches12Repository;
    }

    /**
     * {@code POST  /branches-12-s} : Create a new branches12.
     *
     * @param branches12 the branches12 to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new branches12, or with status {@code 400 (Bad Request)} if the branches12 has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<Branches12> createBranches12(@RequestBody Branches12 branches12) throws URISyntaxException {
        LOG.debug("REST request to save Branches12 : {}", branches12);
        if (branches12.getId() != null) {
            throw new BadRequestAlertException("A new branches12 cannot already have an ID", ENTITY_NAME, "idexists");
        }
        branches12 = branches12Repository.save(branches12);
        return ResponseEntity.created(new URI("/api/branches-12-s/" + branches12.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, false, ENTITY_NAME, branches12.getId().toString()))
            .body(branches12);
    }

    /**
     * {@code PUT  /branches-12-s/:id} : Updates an existing branches12.
     *
     * @param id the id of the branches12 to save.
     * @param branches12 the branches12 to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated branches12,
     * or with status {@code 400 (Bad Request)} if the branches12 is not valid,
     * or with status {@code 500 (Internal Server Error)} if the branches12 couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Branches12> updateBranches12(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody Branches12 branches12
    ) throws URISyntaxException {
        LOG.debug("REST request to update Branches12 : {}, {}", id, branches12);
        if (branches12.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, branches12.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!branches12Repository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        branches12 = branches12Repository.save(branches12);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, branches12.getId().toString()))
            .body(branches12);
    }

    /**
     * {@code PATCH  /branches-12-s/:id} : Partial updates given fields of an existing branches12, field will ignore if it is null
     *
     * @param id the id of the branches12 to save.
     * @param branches12 the branches12 to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated branches12,
     * or with status {@code 400 (Bad Request)} if the branches12 is not valid,
     * or with status {@code 404 (Not Found)} if the branches12 is not found,
     * or with status {@code 500 (Internal Server Error)} if the branches12 couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<Branches12> partialUpdateBranches12(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody Branches12 branches12
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update Branches12 partially : {}, {}", id, branches12);
        if (branches12.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, branches12.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!branches12Repository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<Branches12> result = branches12Repository
            .findById(branches12.getId())
            .map(existingBranches12 -> {
                updateIfPresent(existingBranches12::setSeqNo, branches12.getSeqNo());
                updateIfPresent(existingBranches12::setName, branches12.getName());
                updateIfPresent(existingBranches12::setFiveElement, branches12.getFiveElement());
                updateIfPresent(existingBranches12::setSolarName, branches12.getSolarName());
                updateIfPresent(existingBranches12::setHiddenStems, branches12.getHiddenStems());
                updateIfPresent(existingBranches12::setBoneWeight, branches12.getBoneWeight());

                return existingBranches12;
            })
            .map(branches12Repository::save);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, branches12.getId().toString())
        );
    }

    /**
     * {@code GET  /branches-12-s} : get all the Branches 12s.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Branches 12s in body.
     */
    @GetMapping("")
    public ResponseEntity<List<Branches12>> getAllBranches12s(@org.springdoc.core.annotations.ParameterObject Pageable pageable) {
        LOG.debug("REST request to get a page of Branches12s");
        Page<Branches12> page = branches12Repository.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /branches-12-s/:id} : get the "id" branches12.
     *
     * @param id the id of the branches12 to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the branches12, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Branches12> getBranches12(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Branches12 : {}", id);
        Optional<Branches12> branches12 = branches12Repository.findById(id);
        return ResponseUtil.wrapOrNotFound(branches12);
    }

    /**
     * {@code DELETE  /branches-12-s/:id} : delete the "id" branches12.
     *
     * @param id the id of the branches12 to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBranches12(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete Branches12 : {}", id);
        branches12Repository.deleteById(id);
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
