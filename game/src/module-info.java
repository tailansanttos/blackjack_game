module game {
    requires java.rmi;

    exports comum;
    exports servidor;

    opens comum to java.rmi;
}