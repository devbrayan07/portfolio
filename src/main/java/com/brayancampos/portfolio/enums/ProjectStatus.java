package com.brayancampos.portfolio.enums;

public enum ProjectStatus {
    IN_DEVELOPMENT("Em desenvolvimento"),
    COMPLETED("Concluído"),
    PAUSED("Pausado"),
    ARCHIVED("Arquivado");


    private final String label;

    ProjectStatus(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
