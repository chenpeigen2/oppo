package com.oplus.systemui.qs.helper;

import android.content.ComponentName;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.qs.util.QsSettingsValueProxy;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class QSTileHostHelper$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ QSTileHostHelper f$0;

    @Override // java.lang.Runnable
    public final void run() {
        QSTileHostHelper qSTileHostHelper = this.f$0;
        String tileSettings = QsSettingsValueProxy.getTileSettings(qSTileHostHelper.mContext);
        ArrayList arrayList = new ArrayList();
        for (String str : tileSettings == null ? qSTileHostHelper.getDefaultTileSpecs(qSTileHostHelper.mContext) : Arrays.asList(tileSettings.split(","))) {
            if (str.startsWith("custom(")) {
                if (!QSTileHostHelper.isComponentAvailable(qSTileHostHelper.mContext, ComponentName.unflattenFromString(str.substring(7, str.length() - 1)))) {
                    LogUtil.i(LogUtil.TAG_QS, "QSTileHostHelper", "checkDefaultComponentAvailable remove tileSpec ".concat(str));
                    arrayList.add(str);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            qSTileHostHelper.mHost.removeTile((String) obj);
        }
    }
}
