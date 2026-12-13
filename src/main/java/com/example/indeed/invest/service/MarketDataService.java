package com.example.indeed.invest.service;

import com.example.indeed.invest.client.MarketDataClient;
import com.example.indeed.invest.dto.CompanyProfileDTO;
import com.example.indeed.invest.dto.StockIndexDTO;
import com.example.indeed.invest.exception.StockNotFoundException;
import com.example.indeed.invest.model.ExternalStockResponse;
import com.example.indeed.invest.model.StockIndex;
import com.example.indeed.invest.repository.StockIndexRepo;
import com.example.indeed.invest.utility.DateTimeFormat;
import com.example.indeed.invest.utility.NumberUtility;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MarketDataService {

    private static final Logger log = LoggerFactory.getLogger(MarketDataService.class);
    private final MarketDataClient marketDataClient;
    private final StockIndexRepo repo;

    /**
     * Retrieves the stock price details for the given symbol.
     *
     * <p>This method first attempts to find the stock index data in the local
     * database. If the data is not available, it fetches the information from
     * the external CSE market data API, persists the retrieved data, and returns
     * the corresponding {@link StockIndexDTO}.</p>
     *
     * <p>If the stock symbol cannot be found in either the database or the external
     * data source, a {@link StockNotFoundException} is thrown.</p>
     *
     * @param symbol the stock symbol used to identify the stock index
     * @return a {@link StockIndexDTO} containing the stock price details
     * @throws StockNotFoundException if the stock symbol is not found in both
     *         the database and the external market data source
     */
    public StockIndexDTO getStockPrice(String symbol) throws StockNotFoundException {
        StockIndex index = repo.findBySymbol(symbol);

        if (index != null) {
            log.info("Found {} in DB", symbol);
            return getStockIndexDto(index);
        }

        log.info("{} not found in DB. Fetching from CSE API", symbol);
        ExternalStockResponse response = marketDataClient.getStockPrice(symbol);

        if (response == null) {
            throw new StockNotFoundException(symbol);
        }

        StockIndex stockIndex = saveStockIndex(response);
        return getStockIndexDto(stockIndex);

    }

    public CompanyProfileDTO getCompanyProfile(String symbol) throws StockNotFoundException {
        StockIndex index = repo.findBySymbol(symbol);

        if (index != null) {
            log.info("Found {} in DB", symbol);
            return getCompanyProfile(index);
        }
        throw new StockNotFoundException(symbol);
    }



    /**
     * Converts a {@link StockIndex} entity into a {@link StockIndexDTO}.
     *
     * <p>This method maps all relevant stock index fields from the persistence
     * model to a Data Transfer Object (DTO) used for external communication.
     * It ensures that internal entity details are not exposed directly to
     * consumers of the service layer.</p>
     *
     * @param index the {@link StockIndex} entity retrieved from the database
     * @return a fully populated {@link StockIndexDTO} containing stock index details
     */
    private StockIndexDTO getStockIndexDto(StockIndex index) {
        return StockIndexDTO.builder()
                .id(index.getId())
                .symbol(index.getSymbol())
                .name(index.getName())
                .isin(index.getIsin())
                .issueDate(index.getIssueDate())
                .quantityIssued(index.getQuantityIssued())
                .parValue(index.getParValue())
                .issuedPrice(index.getIssuedPrice())
                .lastTradedPrice(index.getLastTradedPrice())
                .hiTrade(index.getHiTrade())
                .lowTrade(index.getLowTrade())
                .closingPrice(index.getClosingPrice())
                .marketCap(index.getMarketCap())
                .marketCapPercentage(index.getMarketCapPercentage())
                .symbolIndexShareVolume(index.getSymbolIndexShareVolume())
                .change(index.getChange())
                .changePercentage(index.getChangePercentage())
                .build();
    }

    /**
     *
     * @param index
     * @return
     */
    private CompanyProfileDTO getCompanyProfile(StockIndex index) {
        return CompanyProfileDTO.builder()
                .symbol(index.getSymbol())
                .companyName(index.getName())
                .description(index.getCompanyProfile().getCompanyProfile())
                .sector(index.getCompanyProfile().getSector())
                .industry(index.getCompanyProfile().getIndustry())
                .listedSince(String.valueOf(index.getCompanyProfile().getListedSince()))
                .headquarters(index.getCompanyProfile().getLocation())
                .website(index.getCompanyProfile().getWebsite())
                .marketCap(NumberUtility.financialNumberCompact(index.getMarketCap()))
                .revenueGrowth(index.getCompanyProfile().getRevGrowth())
                .profitGrowth(index.getCompanyProfile().getProfitGrowth())
                .eps(index.getCompanyProfile().getEps())
                .peRatio(index.getCompanyProfile().getPe())
                .dividendYield(index.getCompanyProfile().getDividendYield())
                .businessSegments(index.getCompanyProfile().getSegments().split(","))
                .build();
    }


    /**
     * Persists stock index data retrieved from an external market data source.
     *
     * <p>This method converts the given {@link ExternalStockResponse} into a
     * {@link StockIndex} entity and saves it to the database using the repository.
     * It encapsulates the persistence logic while delegating object construction
     * to a dedicated mapping method.</p>
     *
     * @param stockIndex the external stock response containing stock index data
     * @return the persisted {@link StockIndex} entity
     */
    private StockIndex saveStockIndex(ExternalStockResponse stockIndex) {
        StockIndex newIndex = getStockIndex(stockIndex);
        repo.save(newIndex);
        return newIndex;
    }

    /**
     * Creates a {@link StockIndex} entity from an external stock market response.
     *
     * <p>This method maps stock index attributes from {@link ExternalStockResponse}
     * into a new {@link StockIndex} domain entity. It performs no database operations
     * and is solely responsible for transforming external data into the internal
     * persistence model.</p>
     *
     * @param stockIndex the external stock response containing raw stock index data
     * @return a newly constructed {@link StockIndex} entity
     */
    private static StockIndex getStockIndex(ExternalStockResponse stockIndex) {
        StockIndex newIndex = new StockIndex();
        newIndex.setSymbol(stockIndex.getReqSymbolInfo().getSymbol());
        newIndex.setName(stockIndex.getReqSymbolInfo().getName());
        newIndex.setIsin(stockIndex.getReqSymbolInfo().getIsin());
        newIndex.setIssueDate(DateTimeFormat.getDateFromString(stockIndex.getReqSymbolInfo().getIssueDate(), DateTimeFormat.dd_MMM_yyyy));
        newIndex.setQuantityIssued(stockIndex.getReqSymbolInfo().getQuantityIssued());
        newIndex.setParValue(stockIndex.getReqSymbolInfo().getParValue());
        newIndex.setIssuedPrice(stockIndex.getReqSymbolInfo().getIssuedPrice());
        newIndex.setLastTradedPrice(stockIndex.getReqSymbolInfo().getLastTradedPrice());
        newIndex.setHiTrade(stockIndex.getReqSymbolInfo().getHiTrade());
        newIndex.setLowTrade(stockIndex.getReqSymbolInfo().getLowTrade());
        newIndex.setClosingPrice(stockIndex.getReqSymbolInfo().getClosingPrice());
        newIndex.setMarketCap(stockIndex.getReqSymbolInfo().getMarketCap());
        newIndex.setMarketCapPercentage(stockIndex.getReqSymbolInfo().getMarketCapPercentage());
        newIndex.setSymbolIndexShareVolume(stockIndex.getReqSymbolInfo().getSymbolIndexShareVolume());
        newIndex.setChange(stockIndex.getReqSymbolInfo().getChange());
        newIndex.setChangePercentage(stockIndex.getReqSymbolInfo().getChangePercentage());
        return newIndex;
    }
}
