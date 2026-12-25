package com.android.systemui.screenshot.appclips;

import com.android.systemui.screenshot.AssistContentRequester;
import com.google.common.util.concurrent.SettableFuture;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AppClipsViewModel$$ExternalSyntheticLambda13 implements AssistContentRequester.Callback {
    public /* synthetic */ AppClipsViewModel f$0;
    public /* synthetic */ SettableFuture f$1;
    public /* synthetic */ InternalTaskInfo f$2;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00ac  */
    @Override // com.android.systemui.screenshot.AssistContentRequester.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onAssistContentAvailable(android.app.assist.AssistContent r9) {
        /*
            r8 = this;
            com.android.systemui.screenshot.appclips.AppClipsViewModel r0 = r8.f$0
            com.google.common.util.concurrent.SettableFuture r1 = r8.f$1
            com.android.systemui.screenshot.appclips.InternalTaskInfo r8 = r8.f$2
            r0.getClass()
            com.android.systemui.log.DebugLogger r2 = com.android.systemui.log.DebugLogger.INSTANCE
            com.android.systemui.screenshot.appclips.AppClipsViewModel$$ExternalSyntheticLambda12 r3 = new com.android.systemui.screenshot.appclips.AppClipsViewModel$$ExternalSyntheticLambda12
            r4 = 1
            r3.<init>(r4)
            r3.f$0 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r2.logcatMessage(r0, r3)
            java.lang.String r3 = r8.getTopActivityAppName()
            android.graphics.drawable.Drawable r5 = r8.getTopActivityAppIcon()
            java.lang.String r6 = r8.getTopActivityPackageName()
            android.content.pm.PackageManager r7 = r8.getPackageManager()
            android.content.Intent r6 = com.android.systemui.screenshot.appclips.AppClipsViewModel.getMainLauncherIntentForTask(r7, r6)
            android.content.ClipData r3 = android.content.ClipData.newIntent(r3, r6)
            com.android.systemui.screenshot.appclips.InternalBacklinksData$BacklinksData r6 = new com.android.systemui.screenshot.appclips.InternalBacklinksData$BacklinksData
            r6.<init>(r3, r5)
            if (r9 != 0) goto L3a
            goto Lb5
        L3a:
            boolean r3 = r9.isAppProvidedWebUri()
            if (r3 == 0) goto L78
            com.android.systemui.screenshot.appclips.AppClipsViewModel$$ExternalSyntheticLambda0 r3 = new com.android.systemui.screenshot.appclips.AppClipsViewModel$$ExternalSyntheticLambda0
            r3.<init>(r4)
            r2.logcatMessage(r0, r3)
            android.net.Uri r3 = r9.getWebUri()
            android.content.Intent r4 = new android.content.Intent
            java.lang.String r5 = "android.intent.action.VIEW"
            r4.<init>(r5)
            android.content.Intent r4 = r4.setData(r3)
            com.android.systemui.screenshot.appclips.BacklinkDisplayInfo r4 = r0.getInfoThatResolvesIntent(r4, r8)
            if (r4 == 0) goto L78
            com.android.systemui.screenshot.appclips.AppClipsViewModel$$ExternalSyntheticLambda0 r8 = new com.android.systemui.screenshot.appclips.AppClipsViewModel$$ExternalSyntheticLambda0
            r9 = 2
            r8.<init>(r9)
            r2.logcatMessage(r0, r8)
            com.android.systemui.screenshot.appclips.InternalBacklinksData$BacklinksData r6 = new com.android.systemui.screenshot.appclips.InternalBacklinksData$BacklinksData
            java.lang.String r8 = r4.getDisplayLabel()
            android.content.ClipData r8 = android.content.ClipData.newRawUri(r8, r3)
            android.graphics.drawable.Drawable r9 = r4.getAppIcon()
            r6.<init>(r8, r9)
            goto Lb5
        L78:
            boolean r3 = r9.isAppProvidedIntent()
            if (r3 == 0) goto Lac
            com.android.systemui.screenshot.appclips.AppClipsViewModel$$ExternalSyntheticLambda0 r3 = new com.android.systemui.screenshot.appclips.AppClipsViewModel$$ExternalSyntheticLambda0
            r4 = 3
            r3.<init>(r4)
            r2.logcatMessage(r0, r3)
            android.content.Intent r9 = r9.getIntent()
            com.android.systemui.screenshot.appclips.BacklinkDisplayInfo r8 = r0.getInfoThatResolvesIntent(r9, r8)
            if (r8 == 0) goto Lac
            com.android.systemui.screenshot.appclips.AppClipsViewModel$$ExternalSyntheticLambda0 r3 = new com.android.systemui.screenshot.appclips.AppClipsViewModel$$ExternalSyntheticLambda0
            r4 = 4
            r3.<init>(r4)
            r2.logcatMessage(r0, r3)
            com.android.systemui.screenshot.appclips.InternalBacklinksData$BacklinksData r6 = new com.android.systemui.screenshot.appclips.InternalBacklinksData$BacklinksData
            java.lang.String r0 = r8.getDisplayLabel()
            android.content.ClipData r9 = android.content.ClipData.newIntent(r0, r9)
            android.graphics.drawable.Drawable r8 = r8.getAppIcon()
            r6.<init>(r9, r8)
            goto Lb5
        Lac:
            com.android.systemui.screenshot.appclips.AppClipsViewModel$$ExternalSyntheticLambda0 r8 = new com.android.systemui.screenshot.appclips.AppClipsViewModel$$ExternalSyntheticLambda0
            r9 = 5
            r8.<init>(r9)
            r2.logcatMessage(r0, r8)
        Lb5:
            r1.set(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.appclips.AppClipsViewModel$$ExternalSyntheticLambda13.onAssistContentAvailable(android.app.assist.AssistContent):void");
    }
}
