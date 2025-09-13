package group.litfish.litfishgroupquotations.controller;

import group.litfish.litfishgroupquotations.UtilsEntity.TableDataInfo;
import group.litfish.litfishgroupquotations.entity.Quotation;
import group.litfish.litfishgroupquotations.service.QuotationService;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/quotation")
public class QuotationController {

//    @Autowired
//    private QuotationService quotationService;

    @DubboReference
    private QuotationService quotationService;

    @PostMapping("/getQuotation")
    public TableDataInfo getQuotation(Quotation quotation){
        List<Quotation> quotationList = quotationService.getQuotationList(quotation);
        return TableDataInfo.getDataTable(quotationList);
    }
}
