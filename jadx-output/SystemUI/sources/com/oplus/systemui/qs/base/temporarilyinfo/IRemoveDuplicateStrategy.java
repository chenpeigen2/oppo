package com.oplus.systemui.qs.base.temporarilyinfo;

import com.oplus.systemui.qs.base.temporarilyinfo.TemporarilyInfoManager;
import java.util.ArrayDeque;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IRemoveDuplicateStrategy {
    void handleDuplicate(TemporarilyInfoManager.Element element, ArrayDeque<TemporarilyInfoManager.Element> arrayDeque);
}
