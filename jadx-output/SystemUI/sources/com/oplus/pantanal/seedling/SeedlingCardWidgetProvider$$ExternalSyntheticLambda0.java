package com.oplus.pantanal.seedling;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class SeedlingCardWidgetProvider$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SeedlingCardWidgetProvider f$0;

    public /* synthetic */ SeedlingCardWidgetProvider$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        SeedlingCardWidgetProvider seedlingCardWidgetProvider = this.f$0;
        switch (i) {
            case 0:
                seedlingCardWidgetProvider.checkInitChannel();
                break;
            default:
                seedlingCardWidgetProvider.initChannel();
                break;
        }
    }
}
