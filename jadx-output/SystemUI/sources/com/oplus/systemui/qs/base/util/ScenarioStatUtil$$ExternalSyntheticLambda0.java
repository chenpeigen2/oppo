package com.oplus.systemui.qs.base.util;

import android.text.TextUtils;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.oplus.systemui.qs.base.util.ScenarioStatUtil;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ScenarioStatUtil$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return ((ScenarioStatUtil.ScenarioStat) obj).toString();
            default:
                Map.Entry entry = (Map.Entry) obj;
                String str = (String) entry.getKey();
                Integer num = (Integer) entry.getValue();
                if (TextUtils.isEmpty(str)) {
                    return "";
                }
                return str + UserA11yQsShortcutsRepository.SETTING_SEPARATOR + num;
        }
    }
}
