package com.android.systemui.keyguard.domain.interactor;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import android.provider.Settings;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NaturalScrollingSettingObserver {
    private final NaturalScrollingSettingObserver$contentObserver$1 contentObserver;
    private final Context context;
    private final Handler handler;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.database.ContentObserver, com.android.systemui.keyguard.domain.interactor.NaturalScrollingSettingObserver$contentObserver$1] */
    public NaturalScrollingSettingObserver(final Handler handler, Context context) {
        this.handler = handler;
        this.context = context;
        ?? r0 = new ContentObserver(handler) { // from class: com.android.systemui.keyguard.domain.interactor.NaturalScrollingSettingObserver$contentObserver$1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                Settings.System.getIntForUser(this.this$0.context.getContentResolver(), "touchpad_natural_scrolling", -2);
            }
        };
        this.contentObserver = r0;
        context.getContentResolver().registerContentObserver(Settings.System.getUriFor("touchpad_natural_scrolling"), false, r0);
    }

    public final void setNaturalScrollingEnabled(boolean z) {
    }
}
