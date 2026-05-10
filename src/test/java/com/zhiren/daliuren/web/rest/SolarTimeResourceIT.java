package com.zhiren.daliuren.web.rest;

import static com.zhiren.daliuren.domain.SolarTimeAsserts.*;
import static com.zhiren.daliuren.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.zhiren.daliuren.IntegrationTest;
import com.zhiren.daliuren.domain.SolarTime;
import com.zhiren.daliuren.repository.SolarTimeRepository;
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
 * Integration tests for the {@link SolarTimeResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class SolarTimeResourceIT {

    private static final Integer DEFAULT_SEQ_NO = 1;
    private static final Integer UPDATED_SEQ_NO = 2;

    private static final String DEFAULT_SOLAR_NAME = "AAAAAAAAAA";
    private static final String UPDATED_SOLAR_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_SOLAR_TIME = "AAAAAAAAAA";
    private static final String UPDATED_SOLAR_TIME = "BBBBBBBBBB";

    private static final String DEFAULT_LUNAR_TIME = "AAAAAAAAAA";
    private static final String UPDATED_LUNAR_TIME = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/solar-times";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private SolarTimeRepository solarTimeRepository;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restSolarTimeMockMvc;

    private SolarTime solarTime;

    private SolarTime insertedSolarTime;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static SolarTime createEntity() {
        return new SolarTime()
            .seqNo(DEFAULT_SEQ_NO)
            .solarName(DEFAULT_SOLAR_NAME)
            .solarTime(DEFAULT_SOLAR_TIME)
            .lunarTime(DEFAULT_LUNAR_TIME);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static SolarTime createUpdatedEntity() {
        return new SolarTime()
            .seqNo(UPDATED_SEQ_NO)
            .solarName(UPDATED_SOLAR_NAME)
            .solarTime(UPDATED_SOLAR_TIME)
            .lunarTime(UPDATED_LUNAR_TIME);
    }

    @BeforeEach
    void initTest() {
        solarTime = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedSolarTime != null) {
            solarTimeRepository.delete(insertedSolarTime);
            insertedSolarTime = null;
        }
    }

    @Test
    @Transactional
    void createSolarTime() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the SolarTime
        var returnedSolarTime = om.readValue(
            restSolarTimeMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarTime)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            SolarTime.class
        );

        // Validate the SolarTime in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertSolarTimeUpdatableFieldsEquals(returnedSolarTime, getPersistedSolarTime(returnedSolarTime));

        insertedSolarTime = returnedSolarTime;
    }

    @Test
    @Transactional
    void createSolarTimeWithExistingId() throws Exception {
        // Create the SolarTime with an existing ID
        solarTime.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restSolarTimeMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarTime)))
            .andExpect(status().isBadRequest());

        // Validate the SolarTime in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllSolarTimes() throws Exception {
        // Initialize the database
        insertedSolarTime = solarTimeRepository.saveAndFlush(solarTime);

        // Get all the solarTimeList
        restSolarTimeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(solarTime.getId().intValue())))
            .andExpect(jsonPath("$.[*].seqNo").value(hasItem(DEFAULT_SEQ_NO)))
            .andExpect(jsonPath("$.[*].solarName").value(hasItem(DEFAULT_SOLAR_NAME)))
            .andExpect(jsonPath("$.[*].solarTime").value(hasItem(DEFAULT_SOLAR_TIME)))
            .andExpect(jsonPath("$.[*].lunarTime").value(hasItem(DEFAULT_LUNAR_TIME)));
    }

    @Test
    @Transactional
    void getSolarTime() throws Exception {
        // Initialize the database
        insertedSolarTime = solarTimeRepository.saveAndFlush(solarTime);

        // Get the solarTime
        restSolarTimeMockMvc
            .perform(get(ENTITY_API_URL_ID, solarTime.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(solarTime.getId().intValue()))
            .andExpect(jsonPath("$.seqNo").value(DEFAULT_SEQ_NO))
            .andExpect(jsonPath("$.solarName").value(DEFAULT_SOLAR_NAME))
            .andExpect(jsonPath("$.solarTime").value(DEFAULT_SOLAR_TIME))
            .andExpect(jsonPath("$.lunarTime").value(DEFAULT_LUNAR_TIME));
    }

    @Test
    @Transactional
    void getNonExistingSolarTime() throws Exception {
        // Get the solarTime
        restSolarTimeMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingSolarTime() throws Exception {
        // Initialize the database
        insertedSolarTime = solarTimeRepository.saveAndFlush(solarTime);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the solarTime
        SolarTime updatedSolarTime = solarTimeRepository.findById(solarTime.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedSolarTime are not directly saved in db
        em.detach(updatedSolarTime);
        updatedSolarTime.seqNo(UPDATED_SEQ_NO).solarName(UPDATED_SOLAR_NAME).solarTime(UPDATED_SOLAR_TIME).lunarTime(UPDATED_LUNAR_TIME);

        restSolarTimeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedSolarTime.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedSolarTime))
            )
            .andExpect(status().isOk());

        // Validate the SolarTime in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedSolarTimeToMatchAllProperties(updatedSolarTime);
    }

    @Test
    @Transactional
    void putNonExistingSolarTime() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarTime.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restSolarTimeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, solarTime.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarTime))
            )
            .andExpect(status().isBadRequest());

        // Validate the SolarTime in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchSolarTime() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarTime.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSolarTimeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(solarTime))
            )
            .andExpect(status().isBadRequest());

        // Validate the SolarTime in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamSolarTime() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarTime.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSolarTimeMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarTime)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the SolarTime in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateSolarTimeWithPatch() throws Exception {
        // Initialize the database
        insertedSolarTime = solarTimeRepository.saveAndFlush(solarTime);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the solarTime using partial update
        SolarTime partialUpdatedSolarTime = new SolarTime();
        partialUpdatedSolarTime.setId(solarTime.getId());

        partialUpdatedSolarTime.solarName(UPDATED_SOLAR_NAME).lunarTime(UPDATED_LUNAR_TIME);

        restSolarTimeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedSolarTime.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedSolarTime))
            )
            .andExpect(status().isOk());

        // Validate the SolarTime in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertSolarTimeUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedSolarTime, solarTime),
            getPersistedSolarTime(solarTime)
        );
    }

    @Test
    @Transactional
    void fullUpdateSolarTimeWithPatch() throws Exception {
        // Initialize the database
        insertedSolarTime = solarTimeRepository.saveAndFlush(solarTime);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the solarTime using partial update
        SolarTime partialUpdatedSolarTime = new SolarTime();
        partialUpdatedSolarTime.setId(solarTime.getId());

        partialUpdatedSolarTime
            .seqNo(UPDATED_SEQ_NO)
            .solarName(UPDATED_SOLAR_NAME)
            .solarTime(UPDATED_SOLAR_TIME)
            .lunarTime(UPDATED_LUNAR_TIME);

        restSolarTimeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedSolarTime.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedSolarTime))
            )
            .andExpect(status().isOk());

        // Validate the SolarTime in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertSolarTimeUpdatableFieldsEquals(partialUpdatedSolarTime, getPersistedSolarTime(partialUpdatedSolarTime));
    }

    @Test
    @Transactional
    void patchNonExistingSolarTime() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarTime.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restSolarTimeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, solarTime.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(solarTime))
            )
            .andExpect(status().isBadRequest());

        // Validate the SolarTime in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchSolarTime() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarTime.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSolarTimeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(solarTime))
            )
            .andExpect(status().isBadRequest());

        // Validate the SolarTime in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamSolarTime() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarTime.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSolarTimeMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(solarTime)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the SolarTime in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteSolarTime() throws Exception {
        // Initialize the database
        insertedSolarTime = solarTimeRepository.saveAndFlush(solarTime);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the solarTime
        restSolarTimeMockMvc
            .perform(delete(ENTITY_API_URL_ID, solarTime.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return solarTimeRepository.count();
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

    protected SolarTime getPersistedSolarTime(SolarTime solarTime) {
        return solarTimeRepository.findById(solarTime.getId()).orElseThrow();
    }

    protected void assertPersistedSolarTimeToMatchAllProperties(SolarTime expectedSolarTime) {
        assertSolarTimeAllPropertiesEquals(expectedSolarTime, getPersistedSolarTime(expectedSolarTime));
    }

    protected void assertPersistedSolarTimeToMatchUpdatableProperties(SolarTime expectedSolarTime) {
        assertSolarTimeAllUpdatablePropertiesEquals(expectedSolarTime, getPersistedSolarTime(expectedSolarTime));
    }
}
