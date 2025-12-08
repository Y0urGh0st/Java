module order.app {
    requires order.domain;
    requires order.processing;
    requires java.sql;

    requires javafaker;
    requires static lombok;
}