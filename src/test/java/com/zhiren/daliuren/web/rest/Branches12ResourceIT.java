package com.zhiren.daliuren.web.rest;

import static com.zhiren.daliuren.domain.Branches12Asserts.*;
import static com.zhiren.daliuren.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.zhiren.daliuren.IntegrationTest;
import com.zhiren.daliuren.domain.Branches12;
import com.zhiren.daliuren.repository.Branches12Repository;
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
 * Integration tests for the {@link Branches12Resource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class Branches12ResourceIT {

    private static final Integer DEFAULT_SEQ_NO = 1;
    private static final Integer UPDATED_SEQ_NO = 2;

    private static final String DEFAULT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_FIVE_ELEMENT = "AAAAAAAAAA";
    private static final String UPDATED_FIVE_ELEMENT = "BBBBBBBBBB";

    private static final String DEFAULT_SOLAR_NAME = "AAAAAAAAAA";
    private static final String UPDATED_SOLAR_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_HIDDEN_STEMS = "AAAAAAAAAA";
    private static final String UPDATED_HIDDEN_STEMS = "BBBBBBBBBB";

    private static final Integer DEFAULT_BONE_WEIGHT = 1;
    private static final Integer UPDATED_BONE_WEIGHT = 2;

    private static final String ENTITY_API_URL = "/api/branches-12-s";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private Branches12Repository branches12Repository;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restBranches12MockMvc;

    private Branches12 branches12;

    private Branches12 insertedBranches12;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Branches12 createEntity() {
        return new Branches12()
            .seqNo(DEFAULT_SEQ_NO)
            .name(DEFAULT_NAME)
            .fiveElement(DEFAULT_FIVE_ELEMENT)
            .solarName(DEFAULT_SOLAR_NAME)
            .hiddenStems(DEFAULT_HIDDEN_STEMS)
            .boneWeight(DEFAULT_BONE_WEIGHT);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Branches12 createUpdatedEntity() {
        return new Branches12()
            .seqNo(UPDATED_SEQ_NO)
            .name(UPDATED_NAME)
            .fiveElement(UPDATED_FIVE_ELEMENT)
            .solarName(UPDATED_SOLAR_NAME)
            .hiddenStems(UPDATED_HIDDEN_STEMS)
            .boneWeight(UPDATED_BONE_WEIGHT);
    }

    @BeforeEach
    void initTest() {
        branches12 = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedBranches12 != null) {
            branches12Repository.delete(insertedBranches12);
            insertedBranches12 = null;
        }
    }

    @Test
    @Transactional
    void createBranches12() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Branches12
        var returnedBranches12 = om.readValue(
            restBranches12MockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(branches12)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            Branches12.class
        );

        // Validate the Branches12 in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertBranches12UpdatableFieldsEquals(returnedBranches12, getPersistedBranches12(returnedBranches12));

        insertedBranches12 = returnedBranches12;
    }

    @Test
    @Transactional
    void createBranches12WithExistingId() throws Exception {
        // Create the Branches12 with an existing ID
        branches12.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restBranches12MockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(branches12)))
            .andExpect(status().isBadRequest());

        // Validate the Branches12 in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllBranches12s() throws Exception {
        // Initialize the database
        insertedBranches12 = branches12Repository.saveAndFlush(branches12);

        // Get all the branches12List
        restBranches12MockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(branches12.getId().intValue())))
            .andExpect(jsonPath("$.[*].seqNo").value(hasItem(DEFAULT_SEQ_NO)))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].fiveElement").value(hasItem(DEFAULT_FIVE_ELEMENT)))
            .andExpect(jsonPath("$.[*].solarName").value(hasItem(DEFAULT_SOLAR_NAME)))
            .andExpect(jsonPath("$.[*].hiddenStems").value(hasItem(DEFAULT_HIDDEN_STEMS)))
            .andExpect(jsonPath("$.[*].boneWeight").value(hasItem(DEFAULT_BONE_WEIGHT)));
    }

    @Test
    @Transactional
    void getBranches12() throws Exception {
        // Initialize the database
        insertedBranches12 = branches12Repository.saveAndFlush(branches12);

        // Get the branches12
        restBranches12MockMvc
            .perform(get(ENTITY_API_URL_ID, branches12.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(branches12.getId().intValue()))
            .andExpect(jsonPath("$.seqNo").value(DEFAULT_SEQ_NO))
            .andExpect(jsonPath("$.name").value(DEFAULT_NAME))
            .andExpect(jsonPath("$.fiveElement").value(DEFAULT_FIVE_ELEMENT))
            .andExpect(jsonPath("$.solarName").value(DEFAULT_SOLAR_NAME))
            .andExpect(jsonPath("$.hiddenStems").value(DEFAULT_HIDDEN_STEMS))
            .andExpect(jsonPath("$.boneWeight").value(DEFAULT_BONE_WEIGHT));
    }

    @Test
    @Transactional
    void getNonExistingBranches12() throws Exception {
        // Get the branches12
        restBranches12MockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingBranches12() throws Exception {
        // Initialize the database
        insertedBranches12 = branches12Repository.saveAndFlush(branches12);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the branches12
        Branches12 updatedBranches12 = branches12Repository.findById(branches12.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedBranches12 are not directly saved in db
        em.detach(updatedBranches12);
        updatedBranches12
            .seqNo(UPDATED_SEQ_NO)
            .name(UPDATED_NAME)
            .fiveElement(UPDATED_FIVE_ELEMENT)
            .solarName(UPDATED_SOLAR_NAME)
            .hiddenStems(UPDATED_HIDDEN_STEMS)
            .boneWeight(UPDATED_BONE_WEIGHT);

        restBranches12MockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedBranches12.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedBranches12))
            )
            .andExpect(status().isOk());

        // Validate the Branches12 in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedBranches12ToMatchAllProperties(updatedBranches12);
    }

    @Test
    @Transactional
    void putNonExistingBranches12() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        branches12.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restBranches12MockMvc
            .perform(
                put(ENTITY_API_URL_ID, branches12.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(branches12))
            )
            .andExpect(status().isBadRequest());

        // Validate the Branches12 in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchBranches12() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        branches12.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restBranches12MockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(branches12))
            )
            .andExpect(status().isBadRequest());

        // Validate the Branches12 in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamBranches12() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        branches12.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restBranches12MockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(branches12)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Branches12 in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateBranches12WithPatch() throws Exception {
        // Initialize the database
        insertedBranches12 = branches12Repository.saveAndFlush(branches12);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the branches12 using partial update
        Branches12 partialUpdatedBranches12 = new Branches12();
        partialUpdatedBranches12.setId(branches12.getId());

        partialUpdatedBranches12
            .fiveElement(UPDATED_FIVE_ELEMENT)
            .solarName(UPDATED_SOLAR_NAME)
            .hiddenStems(UPDATED_HIDDEN_STEMS)
            .boneWeight(UPDATED_BONE_WEIGHT);

        restBranches12MockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedBranches12.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedBranches12))
            )
            .andExpect(status().isOk());

        // Validate the Branches12 in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertBranches12UpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedBranches12, branches12),
            getPersistedBranches12(branches12)
        );
    }

    @Test
    @Transactional
    void fullUpdateBranches12WithPatch() throws Exception {
        // Initialize the database
        insertedBranches12 = branches12Repository.saveAndFlush(branches12);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the branches12 using partial update
        Branches12 partialUpdatedBranches12 = new Branches12();
        partialUpdatedBranches12.setId(branches12.getId());

        partialUpdatedBranches12
            .seqNo(UPDATED_SEQ_NO)
            .name(UPDATED_NAME)
            .fiveElement(UPDATED_FIVE_ELEMENT)
            .solarName(UPDATED_SOLAR_NAME)
            .hiddenStems(UPDATED_HIDDEN_STEMS)
            .boneWeight(UPDATED_BONE_WEIGHT);

        restBranches12MockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedBranches12.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedBranches12))
            )
            .andExpect(status().isOk());

        // Validate the Branches12 in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertBranches12UpdatableFieldsEquals(partialUpdatedBranches12, getPersistedBranches12(partialUpdatedBranches12));
    }

    @Test
    @Transactional
    void patchNonExistingBranches12() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        branches12.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restBranches12MockMvc
            .perform(
                patch(ENTITY_API_URL_ID, branches12.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(branches12))
            )
            .andExpect(status().isBadRequest());

        // Validate the Branches12 in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchBranches12() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        branches12.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restBranches12MockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(branches12))
            )
            .andExpect(status().isBadRequest());

        // Validate the Branches12 in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamBranches12() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        branches12.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restBranches12MockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(branches12)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Branches12 in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteBranches12() throws Exception {
        // Initialize the database
        insertedBranches12 = branches12Repository.saveAndFlush(branches12);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the branches12
        restBranches12MockMvc
            .perform(delete(ENTITY_API_URL_ID, branches12.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return branches12Repository.count();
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

    protected Branches12 getPersistedBranches12(Branches12 branches12) {
        return branches12Repository.findById(branches12.getId()).orElseThrow();
    }

    protected void assertPersistedBranches12ToMatchAllProperties(Branches12 expectedBranches12) {
        assertBranches12AllPropertiesEquals(expectedBranches12, getPersistedBranches12(expectedBranches12));
    }

    protected void assertPersistedBranches12ToMatchUpdatableProperties(Branches12 expectedBranches12) {
        assertBranches12AllUpdatablePropertiesEquals(expectedBranches12, getPersistedBranches12(expectedBranches12));
    }
}
