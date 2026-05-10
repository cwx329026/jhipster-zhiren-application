package com.zhiren.daliuren.web.rest;

import static com.zhiren.daliuren.domain.Stems10Asserts.*;
import static com.zhiren.daliuren.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.zhiren.daliuren.IntegrationTest;
import com.zhiren.daliuren.domain.Stems10;
import com.zhiren.daliuren.repository.Stems10Repository;
import jakarta.persistence.EntityManager;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

/**
 * Integration tests for the {@link Stems10Resource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class Stems10ResourceIT {

    private static final Integer DEFAULT_SEQ_NO = 1;
    private static final Integer UPDATED_SEQ_NO = 2;

    private static final String DEFAULT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_EMOLUMENT = "AAAAAAAAAA";
    private static final String UPDATED_EMOLUMENT = "BBBBBBBBBB";

    private static final String DEFAULT_LODGING = "AAAAAAAAAA";
    private static final String UPDATED_LODGING = "BBBBBBBBBB";

    private static final String DEFAULT_FIVE_ELEMENT = "AAAAAAAAAA";
    private static final String UPDATED_FIVE_ELEMENT = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/stems-10-s";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private Stems10Repository stems10Repository;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restStems10MockMvc;

    private Stems10 stems10;

    private Stems10 insertedStems10;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Stems10 createEntity() {
        return new Stems10()
            .seqNo(DEFAULT_SEQ_NO)
            .name(DEFAULT_NAME)
            .emolument(DEFAULT_EMOLUMENT)
            .lodging(DEFAULT_LODGING)
            .fiveElement(DEFAULT_FIVE_ELEMENT);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Stems10 createUpdatedEntity() {
        return new Stems10()
            .seqNo(UPDATED_SEQ_NO)
            .name(UPDATED_NAME)
            .emolument(UPDATED_EMOLUMENT)
            .lodging(UPDATED_LODGING)
            .fiveElement(UPDATED_FIVE_ELEMENT);
    }

    @BeforeEach
    void initTest() {
        stems10 = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedStems10 != null) {
            stems10Repository.delete(insertedStems10);
            insertedStems10 = null;
        }
    }

    @Test
    @Transactional
    void createStems10() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Stems10
        var returnedStems10 = om.readValue(
            restStems10MockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(stems10)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            Stems10.class
        );

        // Validate the Stems10 in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertStems10UpdatableFieldsEquals(returnedStems10, getPersistedStems10(returnedStems10));

        insertedStems10 = returnedStems10;
    }

    @Test
    @Transactional
    void createStems10WithExistingId() throws Exception {
        // Create the Stems10 with an existing ID
        stems10.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restStems10MockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(stems10)))
            .andExpect(status().isBadRequest());

        // Validate the Stems10 in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllStems10s() throws Exception {
        // Initialize the database
        insertedStems10 = stems10Repository.saveAndFlush(stems10);

        // Get all the stems10List
        restStems10MockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(stems10.getId().intValue())))
            .andExpect(jsonPath("$.[*].seqNo").value(hasItem(DEFAULT_SEQ_NO)))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].emolument").value(hasItem(DEFAULT_EMOLUMENT)))
            .andExpect(jsonPath("$.[*].lodging").value(hasItem(DEFAULT_LODGING)))
            .andExpect(jsonPath("$.[*].fiveElement").value(hasItem(DEFAULT_FIVE_ELEMENT)));
    }

    @Test
    @Transactional
    void getStems10() throws Exception {
        // Initialize the database
        insertedStems10 = stems10Repository.saveAndFlush(stems10);

        // Get the stems10
        restStems10MockMvc
            .perform(get(ENTITY_API_URL_ID, stems10.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(stems10.getId().intValue()))
            .andExpect(jsonPath("$.seqNo").value(DEFAULT_SEQ_NO))
            .andExpect(jsonPath("$.name").value(DEFAULT_NAME))
            .andExpect(jsonPath("$.emolument").value(DEFAULT_EMOLUMENT))
            .andExpect(jsonPath("$.lodging").value(DEFAULT_LODGING))
            .andExpect(jsonPath("$.fiveElement").value(DEFAULT_FIVE_ELEMENT));
    }

    @Test
    @Transactional
    void getNonExistingStems10() throws Exception {
        // Get the stems10
        restStems10MockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingStems10() throws Exception {
        // Initialize the database
        insertedStems10 = stems10Repository.saveAndFlush(stems10);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the stems10
        Stems10 updatedStems10 = stems10Repository.findById(stems10.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedStems10 are not directly saved in db
        em.detach(updatedStems10);
        updatedStems10
            .seqNo(UPDATED_SEQ_NO)
            .name(UPDATED_NAME)
            .emolument(UPDATED_EMOLUMENT)
            .lodging(UPDATED_LODGING)
            .fiveElement(UPDATED_FIVE_ELEMENT);

        restStems10MockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedStems10.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedStems10))
            )
            .andExpect(status().isOk());

        // Validate the Stems10 in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedStems10ToMatchAllProperties(updatedStems10);
    }

    @Test
    @Transactional
    void putNonExistingStems10() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        stems10.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restStems10MockMvc
            .perform(put(ENTITY_API_URL_ID, stems10.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(stems10)))
            .andExpect(status().isBadRequest());

        // Validate the Stems10 in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchStems10() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        stems10.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restStems10MockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(stems10))
            )
            .andExpect(status().isBadRequest());

        // Validate the Stems10 in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamStems10() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        stems10.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restStems10MockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(stems10)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Stems10 in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateStems10WithPatch() throws Exception {
        // Initialize the database
        insertedStems10 = stems10Repository.saveAndFlush(stems10);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the stems10 using partial update
        Stems10 partialUpdatedStems10 = new Stems10();
        partialUpdatedStems10.setId(stems10.getId());

        partialUpdatedStems10.name(UPDATED_NAME).lodging(UPDATED_LODGING).fiveElement(UPDATED_FIVE_ELEMENT);

        restStems10MockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedStems10.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedStems10))
            )
            .andExpect(status().isOk());

        // Validate the Stems10 in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertStems10UpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedStems10, stems10), getPersistedStems10(stems10));
    }

    @Test
    @Transactional
    void fullUpdateStems10WithPatch() throws Exception {
        // Initialize the database
        insertedStems10 = stems10Repository.saveAndFlush(stems10);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the stems10 using partial update
        Stems10 partialUpdatedStems10 = new Stems10();
        partialUpdatedStems10.setId(stems10.getId());

        partialUpdatedStems10
            .seqNo(UPDATED_SEQ_NO)
            .name(UPDATED_NAME)
            .emolument(UPDATED_EMOLUMENT)
            .lodging(UPDATED_LODGING)
            .fiveElement(UPDATED_FIVE_ELEMENT);

        restStems10MockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedStems10.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedStems10))
            )
            .andExpect(status().isOk());

        // Validate the Stems10 in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertStems10UpdatableFieldsEquals(partialUpdatedStems10, getPersistedStems10(partialUpdatedStems10));
    }

    @Test
    @Transactional
    void patchNonExistingStems10() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        stems10.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restStems10MockMvc
            .perform(
                patch(ENTITY_API_URL_ID, stems10.getId()).contentType("application/merge-patch+json").content(om.writeValueAsBytes(stems10))
            )
            .andExpect(status().isBadRequest());

        // Validate the Stems10 in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchStems10() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        stems10.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restStems10MockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(stems10))
            )
            .andExpect(status().isBadRequest());

        // Validate the Stems10 in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamStems10() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        stems10.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restStems10MockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(stems10)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Stems10 in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteStems10() throws Exception {
        // Initialize the database
        insertedStems10 = stems10Repository.saveAndFlush(stems10);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the stems10
        restStems10MockMvc
            .perform(delete(ENTITY_API_URL_ID, stems10.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return stems10Repository.count();
    }

    protected void assertIncrementedRepositoryCount(long countBefore) {
        assertThat(countBefore + 1).isEqualTo(getRepositoryCount());
    }

    protected void assertDecrementedRepositoryCount(long countBefore) {
        assertThat(countBefore - 1).isEqualTo(getRepositoryCount());
    }

    protected void assertSameRepositoryCount(long countBefore) {
        assertThat(countBefore).isEqualTo(getRepositoryCount());
    }

    protected Stems10 getPersistedStems10(Stems10 stems10) {
        return stems10Repository.findById(stems10.getId()).orElseThrow();
    }

    protected void assertPersistedStems10ToMatchAllProperties(Stems10 expectedStems10) {
        assertStems10AllPropertiesEquals(expectedStems10, getPersistedStems10(expectedStems10));
    }

    protected void assertPersistedStems10ToMatchUpdatableProperties(Stems10 expectedStems10) {
        assertStems10AllUpdatablePropertiesEquals(expectedStems10, getPersistedStems10(expectedStems10));
    }
}
