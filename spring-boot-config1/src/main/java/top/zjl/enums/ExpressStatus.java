package top.zjl.enums;

/**
 * @Author: zjl
 */
public enum ExpressStatus {
    CREATED("已揽收"),
    WAITING("在途中"),
    DELIVERING("签收");
    private final String label;

    ExpressStatus(String label) {

        this.label = label;
    }
    public String getlabel() {

        return label;
    }
}
