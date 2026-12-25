package com.android.systemui.volume;

import android.content.Context;
import android.content.res.Resources;
import android.util.ArrayMap;
import android.widget.TextView;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class ConfigurableTexts {
    public final Context mContext;
    public final AnonymousClass2 mUpdateAll;
    public final ArrayMap mTexts = new ArrayMap();
    public final ArrayMap mTextLabels = new ArrayMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.ConfigurableTexts$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ ConfigurableTexts this$0;

        @Override // java.lang.Runnable
        public final void run() {
            for (int i = 0; i < this.this$0.mTexts.size(); i++) {
                ((TextView) this.this$0.mTexts.keyAt(i)).setTextSize(2, ((Integer) this.this$0.mTexts.valueAt(i)).intValue());
            }
            for (int i2 = 0; i2 < this.this$0.mTextLabels.size(); i2++) {
                ConfigurableTexts configurableTexts = this.this$0;
                TextView textView = (TextView) configurableTexts.mTextLabels.keyAt(i2);
                int iIntValue = ((Integer) this.this$0.mTextLabels.valueAt(i2)).intValue();
                if (iIntValue >= 0) {
                    try {
                        com.android.settingslib.volume.Util.setText(textView, configurableTexts.mContext.getString(iIntValue));
                    } catch (Resources.NotFoundException unused) {
                    }
                }
            }
        }
    }

    public ConfigurableTexts(Context context) {
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUpdateAll = anonymousClass2;
        this.mContext = context;
    }
}
