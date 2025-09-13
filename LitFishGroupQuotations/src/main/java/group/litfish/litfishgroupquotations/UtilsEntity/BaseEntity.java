package group.litfish.litfishgroupquotations.UtilsEntity;

public class BaseEntity {
    /**
     * 分页大小
     */
    Integer pageSize;

    /**
     * 分页第几页
     */
    Integer pageNum;

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public Integer getPageNum() {
        return pageNum;
    }

    public void setPageNum(Integer pageNum) {
        this.pageNum = pageNum;
    }
}
