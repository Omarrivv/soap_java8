package com.example.rest.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;

/**
 * DTO para respuestas paginadas
 */
@Schema(description = "Respuesta paginada de datos")
public class PagedResponse<T> {

    @Schema(description = "Lista de elementos en esta página")
    private List<T> content;

    @Schema(description = "Número de la página actual (base 0)", example = "0")
    private int page;

    @Schema(description = "Tamaño de la página", example = "10")
    private int size;

    @Schema(description = "Número total de elementos", example = "25")
    private long totalElements;

    @Schema(description = "Número total de páginas", example = "3")
    private int totalPages;

    @Schema(description = "Si es la primera página", example = "true")
    private boolean first;

    @Schema(description = "Si es la última página", example = "false")
    private boolean last;

    @Schema(description = "Si tiene página anterior", example = "false")
    private boolean hasPrevious;

    @Schema(description = "Si tiene página siguiente", example = "true")
    private boolean hasNext;

    // Constructores
    public PagedResponse() {}

    public PagedResponse(List<T> content, int page, int size, long totalElements) {
        this.content = content;
        this.page = page;
        this.size = size;
        this.totalElements = totalElements;
        this.totalPages = (int) Math.ceil((double) totalElements / size);
        this.first = page == 0;
        this.last = page >= (totalPages - 1);
        this.hasPrevious = page > 0;
        this.hasNext = page < (totalPages - 1);
    }

    // Getters y Setters
    public List<T> getContent() {
        return content;
    }

    public void setContent(List<T> content) {
        this.content = content;
    }

    public int getPage() {
        return page;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public long getTotalElements() {
        return totalElements;
    }

    public void setTotalElements(long totalElements) {
        this.totalElements = totalElements;
    }

    public int getTotalPages() {
        return totalPages;
    }

    public void setTotalPages(int totalPages) {
        this.totalPages = totalPages;
    }

    public boolean isFirst() {
        return first;
    }

    public void setFirst(boolean first) {
        this.first = first;
    }

    public boolean isLast() {
        return last;
    }

    public void setLast(boolean last) {
        this.last = last;
    }

    public boolean isHasPrevious() {
        return hasPrevious;
    }

    public void setHasPrevious(boolean hasPrevious) {
        this.hasPrevious = hasPrevious;
    }

    public boolean isHasNext() {
        return hasNext;
    }

    public void setHasNext(boolean hasNext) {
        this.hasNext = hasNext;
    }
}