package com.oplusos.systemui.common.observer;

import android.content.Context;
import android.net.Uri;
import com.oplusos.systemui.common.settingsvalue.CommonSettingsValueProxy;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ChildrenModeObserver extends AbstractObserver {
    public static volatile ChildrenModeObserver sInstance;
    public boolean mIsChildrenMode;

    public static ChildrenModeObserver getInstance() {
        if (sInstance == null) {
            synchronized (ChildrenModeObserver.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new ChildrenModeObserver();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return "children_mode_on";
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Function<String, Uri> getUri() {
        return AbstractObserver.toGlobalUri();
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public final void onChange(boolean z) {
        Context context = getContext();
        if (context == null) {
            return;
        }
        this.mIsChildrenMode = CommonSettingsValueProxy.Companion.getChildrenModeState(context) == 1;
        super.onChange(z);
    }
}
