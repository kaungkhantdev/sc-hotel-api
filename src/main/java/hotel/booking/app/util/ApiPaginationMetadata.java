package hotel.booking.app.util;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiPaginationMetadata {

    @JsonProperty("page_per_items")
    private int pagePerItems;

    @JsonProperty("total_items")
    private long totalItems;

    @JsonProperty("current_page")
    private int currentPage;

    @JsonProperty("next_page")
    private Integer nextPage;

    @JsonProperty("prev_page")
    private Integer prevPage;

    @JsonProperty("last_page")
    private int lastPage;

    /**
     * Constructs the pagination metadata.
     *
     * @param currentPageZeroBased zero-indexed current page from Spring Data Page
     * @param pagePerItems         the page size (number of items per page)
     * @param lastPage             total number of pages
     * @param totalItems           total number of items
     */
    public ApiPaginationMetadata(int currentPageZeroBased, int pagePerItems, int lastPage, long totalItems) {
        // Convert to one-indexed for client responses.
        this.currentPage = currentPageZeroBased + 1;
        this.pagePerItems = pagePerItems;
        this.lastPage = lastPage;
        this.totalItems = totalItems;
        this.nextPage = (this.currentPage < lastPage) ? this.currentPage + 1 : 0;
        this.prevPage = (this.currentPage > 1) ? this.currentPage - 1 : 0;
    }

    // Getters and setters

    public int getPagePerItems() {
        return pagePerItems;
    }

    public void setPagePerItems(int pagePerItems) {
        this.pagePerItems = pagePerItems;
    }

    public long getTotalItems() {
        return totalItems;
    }

    public void setTotalItems(long totalItems) {
        this.totalItems = totalItems;
    }

    public int getCurrentPage() {
        return currentPage;
    }

    public void setCurrentPage(int currentPage) {
        this.currentPage = currentPage;
    }

    public Integer getNextPage() {
        return nextPage;
    }

    public void setNextPage(Integer nextPage) {
        this.nextPage = nextPage;
    }

    public Integer getPrevPage() {
        return prevPage;
    }

    public void setPrevPage(Integer prevPage) {
        this.prevPage = prevPage;
    }

    public int getLastPage() {
        return lastPage;
    }

    public void setLastPage(int lastPage) {
        this.lastPage = lastPage;
    }
}
