package com.android.systemui.statusbar.notification.row.shared;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class HeadsUpStatusBarModel {
    private final CharSequence privateText;
    private final CharSequence publicText;

    public HeadsUpStatusBarModel(CharSequence charSequence, CharSequence charSequence2) {
        this.privateText = charSequence;
        this.publicText = charSequence2;
    }

    public final CharSequence getPrivateText() {
        return this.privateText;
    }

    public final CharSequence getPublicText() {
        return this.publicText;
    }
}
