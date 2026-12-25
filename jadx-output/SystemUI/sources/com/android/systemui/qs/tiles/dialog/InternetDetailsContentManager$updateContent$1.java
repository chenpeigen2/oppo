package com.android.systemui.qs.tiles.dialog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class InternetDetailsContentManager$updateContent$1 implements Runnable {
    public /* synthetic */ boolean $shouldUpdateMobileNetwork;
    public /* synthetic */ InternetDetailsContentManager this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.getInternetContentData$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().postValue(InternetDetailsContentManager.access$getInternetContent(this.this$0, this.$shouldUpdateMobileNetwork));
    }
}
