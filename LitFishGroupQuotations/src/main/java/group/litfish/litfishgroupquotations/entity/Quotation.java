package group.litfish.litfishgroupquotations.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import group.litfish.litfishgroupquotations.UtilsEntity.BaseEntity;

import java.util.Date;
import java.util.StringJoiner;


/**
 * 逆天言论实体类
 */
public class Quotation extends BaseEntity {
    private Long id;

    private String content;

    private String byWho;

    private String howIncredible;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date date;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getByWho() {
        return byWho;
    }

    public void setByWho(String byWho) {
        this.byWho = byWho;
    }

    public String getHowIncredible() {
        return howIncredible;
    }

    public void setHowIncredible(String howIncredible) {
        this.howIncredible = howIncredible;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    @Override
    public String toString() {
        return new StringJoiner(", ", Quotation.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("content='" + content + "'")
                .add("byWho='" + byWho + "'")
                .add("howIncredible='" + howIncredible + "'")
                .add("date=" + date)
                .toString();
    }
}
