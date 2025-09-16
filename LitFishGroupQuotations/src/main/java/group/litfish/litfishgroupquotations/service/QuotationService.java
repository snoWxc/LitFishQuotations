package group.litfish.litfishgroupquotations.service;

import group.litfish.litfishgroupquotations.entity.Quotation;


import java.util.List;

public interface QuotationService {
    List<Quotation> getQuotationList(Quotation quotation);
}
