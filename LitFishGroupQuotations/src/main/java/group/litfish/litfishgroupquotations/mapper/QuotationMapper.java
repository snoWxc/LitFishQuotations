package group.litfish.litfishgroupquotations.mapper;

import group.litfish.litfishgroupquotations.entity.Quotation;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface QuotationMapper {
    List<Quotation> getQuotationList(Quotation quotation);

}
