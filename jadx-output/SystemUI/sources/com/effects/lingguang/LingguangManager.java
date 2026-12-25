package com.effects.lingguang;

import android.animation.AnimatorSet;
import android.content.Context;
import android.view.View;
import com.effects.lingguang.LingguangAnimator;
import com.effects.lingguang.LingguangEffect;
import com.effects.lingguang.sysfx.SysFXView;
import com.innopeaktech.olivelink.server.OliveLink;
import com.innopeaktech.olivelink.server.OliveLinkVersion;
import java.util.UUID;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class LingguangManager {
    SysFXView mAGSLRenderView;
    private LingguangAnimator mAnimator = new LingguangAnimator();
    LingguangEffect mLingguangEffect;
    OliveLink.Server mOliveLinkServer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface PositionsListener {
        public static final int POSITIONS_COUNT = 4;
        public static final int UV_BEND = 1;
        public static final int UV_CHROMAB_OFFSET = 3;
        public static final int UV_POS_Y = 0;
        public static final int UV_THICKNESS = 2;

        void positionsUpdated(float[] fArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LingguangManager(SysFXView sysFXView, Context context, String str, String str2, String str3) {
        OliveLink.Server serverCreateServer = OliveLink.createServer(OliveLinkVersion.VERSION, context, UUID.fromString(str), str2, str3);
        this.mOliveLinkServer = serverCreateServer;
        this.mAGSLRenderView = sysFXView;
        LingguangEffect lingguangEffect = new LingguangEffect(context, (View) sysFXView, serverCreateServer);
        this.mLingguangEffect = lingguangEffect;
        this.mAGSLRenderView.SetEffect(lingguangEffect);
        this.mAnimator.Initialize(this, context, this.mOliveLinkServer);
        this.mLingguangEffect.updateAnimations(this.mAnimator.mAnimationUpdates, true);
    }

    public void addPositionsListener(PositionsListener positionsListener) {
        this.mLingguangEffect.addPositionsListener(positionsListener);
    }

    public LingguangAnimator.AnimationTargets getAnimationControls() {
        return this.mAnimator.animTargets;
    }

    public AnimatorSet getAnimators() {
        return this.mAnimator.mAnimations.mAnimatorSet;
    }

    public LingguangEffect.EffectTargets getEffectControls() {
        return this.mLingguangEffect.mShaderControls;
    }

    public OliveLink.Server getOliveLinkServer() {
        return this.mOliveLinkServer;
    }

    public void release() {
        this.mAGSLRenderView = null;
        this.mAnimator.release();
        this.mLingguangEffect.release();
        this.mOliveLinkServer.discard();
        this.mOliveLinkServer = null;
    }

    public void updateAnimations(float[] fArr, boolean z) {
        this.mLingguangEffect.updateAnimations(fArr, z);
    }
}
