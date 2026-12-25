package com.oplus.systemui.aod.bitmoji;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusBitmojiManager$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusBitmojiManager f$0;

    public /* synthetic */ OplusBitmojiManager$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0095  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r5 = this;
            int r0 = r5.$r8$classId
            java.lang.String r1 = "OplusBitmojiManager"
            java.lang.String r2 = "Aod"
            switch(r0) {
                case 0: goto L24;
                default: goto L9;
            }
        L9:
            boolean r5 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r5 == 0) goto L15
            java.lang.String r5 = "onUserUnlocked"
            com.oplusos.systemui.common.util.LogUtil.d(r2, r1, r5)
        L15:
            com.oplus.systemui.aod.bitmoji.OplusBitmojiHelper r5 = com.oplus.systemui.aod.bitmoji.OplusBitmojiHelper.getInstance()
            r5.registerBitmojiObserver()
            com.oplus.systemui.aod.bitmoji.OplusBitmojiHelper r5 = com.oplus.systemui.aod.bitmoji.OplusBitmojiHelper.getInstance()
            r5.registerCheckUpdateStickerAlarm()
            return
        L24:
            com.oplus.systemui.aod.bitmoji.OplusBitmojiManager r5 = r5.f$0
            com.oplus.systemui.aod.bitmoji.triggers.base.Trigger r0 = r5.mCurrentTrigger
            if (r0 == 0) goto Lbf
            int r3 = r0.getCurrentIndex()
            int r4 = com.oplus.systemui.aod.bitmoji.triggers.base.Trigger.IMAGES_PER_SET
            if (r3 < r4) goto Lbc
            r0.onCompleted()
            com.oplus.systemui.aod.bitmoji.triggers.base.Trigger r0 = r5.mCurrentTrigger
            boolean r3 = r0 instanceof com.oplus.systemui.aod.bitmoji.triggers.TimeTrigger
            if (r3 == 0) goto L48
            java.util.HashMap r0 = r5.mTriggers
            java.lang.String r3 = "date"
            java.lang.Object r0 = r0.get(r3)
            com.oplus.systemui.aod.bitmoji.triggers.base.Trigger r0 = (com.oplus.systemui.aod.bitmoji.triggers.base.Trigger) r0
            r5.mCurrentTrigger = r0
            goto La2
        L48:
            boolean r0 = r0 instanceof com.oplus.systemui.aod.bitmoji.triggers.DateTrigger
            if (r0 == 0) goto L68
            java.util.HashMap r0 = r5.mTriggers
            java.lang.String r3 = "weather"
            java.lang.Object r0 = r0.get(r3)
            com.oplus.systemui.aod.bitmoji.triggers.base.Trigger r0 = (com.oplus.systemui.aod.bitmoji.triggers.base.Trigger) r0
            boolean r0 = r0.isActive()
            if (r0 == 0) goto L68
            java.util.HashMap r0 = r5.mTriggers
            java.lang.Object r0 = r0.get(r3)
            com.oplus.systemui.aod.bitmoji.triggers.base.Trigger r0 = (com.oplus.systemui.aod.bitmoji.triggers.base.Trigger) r0
            r5.mCurrentTrigger = r0
            goto La2
        L68:
            com.oplus.systemui.aod.bitmoji.triggers.base.Trigger r0 = r5.mCurrentTrigger
            boolean r0 = r0.isActive()
            if (r0 == 0) goto L80
            com.oplus.systemui.aod.bitmoji.triggers.base.Trigger r0 = r5.mCurrentTrigger
            int r0 = r0.getPriority()
            r3 = 1
            if (r0 <= r3) goto L80
            java.lang.String r0 = "refresh: currentTrigger priority is bigger than low, can not automatically switch to other triggers"
            com.oplusos.systemui.common.util.LogUtil.i(r2, r1, r0)
            goto La2
        L80:
            com.oplus.systemui.aod.bitmoji.triggers.base.Trigger r0 = r5.mCurrentTrigger
            boolean r3 = r0 instanceof com.oplus.systemui.aod.bitmoji.triggers.base.DelayTrigger
            if (r3 == 0) goto L95
            com.oplus.systemui.aod.bitmoji.triggers.base.DelayTrigger r0 = (com.oplus.systemui.aod.bitmoji.triggers.base.DelayTrigger) r0
            boolean r3 = r0 instanceof com.oplus.systemui.aod.bitmoji.triggers.MusicTrigger
            if (r3 != 0) goto L95
            java.lang.String r0 = r0.getTriggerId()
            r3 = 0
            r5.onTriggerChanged(r0, r3)
            goto La2
        L95:
            java.util.HashMap r0 = r5.mTriggers
            java.lang.String r3 = "time"
            java.lang.Object r0 = r0.get(r3)
            com.oplus.systemui.aod.bitmoji.triggers.base.Trigger r0 = (com.oplus.systemui.aod.bitmoji.triggers.base.Trigger) r0
            r5.mCurrentTrigger = r0
        La2:
            com.oplus.systemui.aod.bitmoji.triggers.base.Trigger r0 = r5.mCurrentTrigger
            r0.prepare()
            com.oplus.systemui.aod.bitmoji.triggers.base.Trigger r0 = r5.mCurrentTrigger
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getSimpleName()
            java.lang.String r3 = "refresh: complete! switch to= "
            java.lang.String r0 = r3.concat(r0)
            com.oplusos.systemui.common.util.LogUtil.i(r2, r1, r0)
            goto Lbf
        Lbc:
            r0.updateImageList()
        Lbf:
            r5.onSenerioChangedIfPossible()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.bitmoji.OplusBitmojiManager$$ExternalSyntheticLambda0.run():void");
    }
}
