package com.oplus.ovoiceskillservice;

import com.oplus.ovoicecommon.bean.ISkillCard;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface ISkillSession {
    void cancel();

    boolean completeAction();

    boolean completeAction(int i, ISkillCard iSkillCard);

    void finish();

    String getActionID();

    Map<String, String> getParameters();

    void setParameters(Map<String, String> map);
}
