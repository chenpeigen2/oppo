package com.oplus.systemui.keyguard.anim;

import com.coui.appcompat.lockview.COUINumericKeyboard;
import com.oplusos.systemui.common.olivelink.OliveLinkConnector;
import com.oplusos.systemui.common.olivelink.SpringType;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusKgdAnimParams$PanelPanoramic$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ OplusKgdAnimParams$PanelPanoramic$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return OliveLinkConnector.safeSpring$default(OliveLinkConnector.INSTANCE, "kgd_anim", "Scale_Spring插值器_亮屏", 0.0f, 0.0f, 0.0f, 110.0f, 0.0f, SpringType.SPRING_INTERPOLATOR, null, "全景AOD场景动画", 284);
            case 1:
                return OliveLinkConnector.safeSpring$default(OliveLinkConnector.INSTANCE, "kgd_anim", "Scrim_Bouncer密码盘触发场景的MessageView动画", 0.0f, 0.3f, 0.0f, 258.0f, 0.0f, SpringType.SPRING_ANIMATION, null, "密码盘相关动画场景", 336);
            case 2:
                return OliveLinkConnector.safeSpring$default(OliveLinkConnector.INSTANCE, "kgd_anim", "Scrim_Bouncer密码盘触发场景的ShowPasswardView动画", 0.0f, 0.3f, 0.0f, 258.0f, 0.0f, SpringType.SPRING_ANIMATION, null, "密码盘相关动画场景", 336);
            case 3:
                return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "kgd_anim", "非localhbm-mask时长", "全景AOD场景动画", 300, 16);
            case 4:
                return OliveLinkConnector.safeSpring$default(OliveLinkConnector.INSTANCE, "kgd_anim", "Scale_Spring插值器_灭屏", 0.0f, 0.0f, 0.0f, 80.0f, 0.0f, SpringType.SPRING_INTERPOLATOR, null, "全景AOD场景动画", 284);
            case 5:
                return OliveLinkConnector.safeSpring$default(OliveLinkConnector.INSTANCE, "kgd_anim", "Wallpaper_Scale_Spring插值器_亮屏", 0.0f, 0.0f, 0.0f, 110.0f, 0.0f, SpringType.SPRING_INTERPOLATOR, null, "全景AOD场景动画", 284);
            case 6:
                return OliveLinkConnector.safeSpring$default(OliveLinkConnector.INSTANCE, "kgd_anim", "Wallpaper_Scale_Spring插值器_灭屏", 0.0f, 0.0f, 0.0f, 80.0f, 0.0f, SpringType.SPRING_INTERPOLATOR, null, "全景AOD场景动画", 284);
            case 7:
                return OliveLinkConnector.safeSpring$default(OliveLinkConnector.INSTANCE, "kgd_anim", "Alpha_Spring插值器", 0.0f, 0.0f, 0.0f, 320.0f, 1.0f, SpringType.SPRING_INTERPOLATOR, null, "全景AOD场景动画", 284);
            case 8:
                return OliveLinkConnector.safeSpring$default(OliveLinkConnector.INSTANCE, "kgd_anim", "MASK_Alpha_Spring插值器_UNLOCK_TO_AOD", 0.0f, 0.0f, 0.0f, 320.0f, 1.0f, SpringType.SPRING_INTERPOLATOR, null, "全景AOD场景动画", 284);
            case 9:
                return OliveLinkConnector.safeSpring$default(OliveLinkConnector.INSTANCE, "kgd_anim", "Alpha_Spring插值器_OFF->AOD", 0.0f, 0.0f, 0.0f, 440.0f, 1.0f, SpringType.SPRING_INTERPOLATOR, null, "全景AOD场景动画", 284);
            case 10:
                return OliveLinkConnector.safeSpring$default(OliveLinkConnector.INSTANCE, "kgd_anim", "Alpha_Spring插值器_AOD->OFF", 0.0f, 0.0f, 0.0f, 110.0f, 1.0f, SpringType.SPRING_INTERPOLATOR, null, "全景AOD场景动画", 284);
            case 11:
                return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "kgd_anim", "黑屏到全景AOD_动画时长", "全景AOD场景动画", 1000, 16);
            case 12:
                return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "kgd_anim", "全景AOD到黑屏_动画时长", "全景AOD场景动画", 1000, 16);
            case 13:
                return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "kgd_anim", "锁屏到全景AOD_元素时长", "全景AOD场景动画", 720, 16);
            case 14:
                return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "kgd_anim", "全景AOD到锁屏_元素时长", "全景AOD场景动画", Integer.valueOf(COUINumericKeyboard.FONT_VARIATION_DEFAULT), 16);
            case 15:
                return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "kgd_anim", "锁屏到全景AOD_壁纸动画时长", "全景AOD场景动画", 720, 16);
            case 16:
                return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "kgd_anim", "全景AOD到锁屏_壁纸动画时长", "全景AOD场景动画", Integer.valueOf(COUINumericKeyboard.FONT_VARIATION_DEFAULT), 16);
            case 17:
                return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "kgd_anim", "应用息屏场景_元素时长", "全景AOD场景动画", 700, 16);
            case 18:
                return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "kgd_anim", "应用息屏场景_应用淡出/远程动画时长", "全景AOD场景动画", 700, 16);
            case 19:
                return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "kgd_anim", "应用息屏场景_盖黑淡入时长", "全景AOD场景动画", 700, 16);
            case 20:
                return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "kgd_anim", "壁纸蒙层alpha", "全景AOD场景动画", Float.valueOf(0.5f), 16);
            case 21:
                return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "kgd_anim", "非localhbm-mask时长", "全景AOD场景动画", 300, 16);
            case 22:
                return OliveLinkConnector.safeSpring$default(OliveLinkConnector.INSTANCE, "kgd_anim", "回弹_Spring参数_上限", 0.0f, 0.0f, 0.0f, 260.0f, 0.8f, SpringType.SPRING_INTERPOLATOR, null, "上滑解锁回弹动画", 284);
            case 23:
                return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "kgd_anim", "刚度_下限_低速", "上滑解锁回弹动画", Float.valueOf(130.0f), 16);
            case 24:
                return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "kgd_anim", "阻尼比_下限_高速", "上滑解锁回弹动画", Float.valueOf(0.6f), 16);
            case 25:
                return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "kgd_anim", "触发速度阈值", "上滑解锁回弹动画", Float.valueOf(200.0f), 16);
            case 26:
                return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "kgd_anim", "速度饱和阈值", "上滑解锁回弹动画", Float.valueOf(25000.0f), 16);
            default:
                return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, "kgd_anim", "Spring最大初速度", "上滑解锁回弹动画", Float.valueOf(2.0f), 16);
        }
    }
}
