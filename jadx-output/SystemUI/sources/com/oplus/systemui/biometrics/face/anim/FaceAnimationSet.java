package com.oplus.systemui.biometrics.face.anim;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Paint;
import android.os.SystemProperties;
import android.util.Log;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.onehanded.OneHandedConstant;
import com.oplus.systemui.keyguard.presentation.view.PresentationLockIconView;
import com.oplus.systemui.keyguard.view.OplusAnimationDrawable;
import com.oplus.systemui.keyguard.view.SequentialDrawableDecorator;
import com.oplus.systemui.keyguard.view.SequentialDrawableDecorator.SequentialDrawableItem;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class FaceAnimationSet {
    public static final int[][][] ALL_ANIM;
    public static final Boolean IS_DEBUG_TEST = Boolean.valueOf(SystemProperties.getBoolean("debug.systemui.faceanimationset", false));

    static {
        int[] iArr = {100};
        int[] iArr2 = {AFConstants.ACTION_DEVICE_STATE_CHANGED};
        int[] iArr3 = {OneHandedConstant.ARROW_BITMAP_WIDTH};
        int[] iArr4 = {108, 102};
        int[] iArr5 = {AFConstants.ACTION_DEVICE_ATTACHED, AFConstants.ACTION_DEVICE_STATE_CHANGED};
        int[] iArr6 = {116, OneHandedConstant.ARROW_BITMAP_WIDTH};
        int[] iArr7 = {105, 101};
        int[] iArr8 = {104, 100};
        int[] iArr9 = {107, 100};
        int[] iArr10 = {AFConstants.ACTION_DEVICE_CONNECTION_FAILED, 100};
        int[] iArr11 = {AFConstants.ACTION_DEVICE_DETACHED, 100};
        int[] iArr12 = {117, 101};
        int[] iArr13 = {105, 101};
        int[] iArr14 = {105, 101};
        ALL_ANIM = new int[][][]{new int[][]{iArr, iArr7, iArr4, null, null, iArr7, null, iArr5, iArr6}, new int[][]{iArr8, new int[]{101}, iArr4, null, iArr8, null, null, iArr5, iArr6}, new int[][]{iArr9, iArr12, new int[]{102}, new int[]{103, 107, 100}, iArr9, iArr12, iArr9, null, null}, new int[][]{null, iArr7, iArr4, null, null, iArr7, null, iArr5, iArr6}, new int[][]{iArr, iArr7, iArr4, null, null, iArr7, null, iArr5, iArr6}, new int[][]{iArr8, iArr7, iArr4, null, iArr8, null, null, iArr5, iArr6}, new int[][]{iArr, iArr7, iArr4, null, null, iArr7, null, iArr5, iArr6}, new int[][]{iArr10, iArr13, null, new int[]{AFConstants.ACTION_DEVICE_ERROR, AFConstants.ACTION_DEVICE_CONNECTION_FAILED, 100}, iArr10, iArr13, iArr10, iArr2, null}, new int[][]{iArr11, iArr14, null, new int[]{AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT, AFConstants.ACTION_DEVICE_DETACHED, 100}, iArr11, iArr14, iArr11, null, iArr3}};
    }

    public static OplusAnimationDrawable createAnimation(int i, int i2, Context context) {
        int i3;
        int i4 = 1;
        Context contextUpdateDisplayConfiguration = KeyguardUtils.Companion.updateDisplayConfiguration(context, true);
        int[] iArr = ALL_ANIM[i][i2];
        if (iArr == null || iArr.length < 1) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i5 = 0;
        for (int i6 : iArr) {
            arrayList.add(getColorAnimationDrawableOptions(contextUpdateDisplayConfiguration, i6, false));
        }
        OplusAnimationDrawable oplusAnimationDrawable = new OplusAnimationDrawable();
        oplusAnimationDrawable.mGlobalLayoutListener = new OplusAnimationDrawable.InnerGlobalLayoutListener();
        SequentialDrawableDecorator sequentialDrawableDecorator = new SequentialDrawableDecorator();
        sequentialDrawableDecorator.mItems = new ArrayList();
        sequentialDrawableDecorator.mIsNeedDecodeOnUxThread = false;
        if (arrayList.size() > 0) {
            sequentialDrawableDecorator.mContext = contextUpdateDisplayConfiguration;
            KeyguardFeatureOption.INSTANCE.getClass();
            sequentialDrawableDecorator.mIsNeedDecodeOnUxThread = KeyguardFeatureOption.isSupportUdfps() || KeyguardFeatureOption.isSupportSidefps();
            sequentialDrawableDecorator.mAnimationDrawable = oplusAnimationDrawable;
            Paint paint = new Paint();
            sequentialDrawableDecorator.mPaint = paint;
            paint.setAntiAlias(true);
            oplusAnimationDrawable.setOneShot(true);
            int i7 = 0;
            while (i7 < arrayList.size()) {
                OplusAnimationDrawable.Options options = (OplusAnimationDrawable.Options) arrayList.get(i7);
                if (options.mOnlyOneFrame) {
                    String name = options.getName();
                    int frames = options.getFrames();
                    int duration = options.getDuration();
                    Resources resources = contextUpdateDisplayConfiguration.getResources();
                    String packageName = contextUpdateDisplayConfiguration.getPackageName();
                    i3 = i4;
                    StringBuilder sb = new StringBuilder();
                    sb.append(name);
                    sb.append('_');
                    int i8 = frames - 1;
                    sb.append(i8);
                    int identifier = resources.getIdentifier(sb.toString(), PresentationLockIconView.DRAWABLE_DEF_TYPE, packageName);
                    if (identifier > 0) {
                        SequentialDrawableDecorator.SequentialDrawableItem sequentialDrawableItem = sequentialDrawableDecorator.new SequentialDrawableItem(identifier);
                        sequentialDrawableDecorator.mItems.add(sequentialDrawableItem);
                        sequentialDrawableDecorator.mAnimationDrawable.addFrame(sequentialDrawableItem, duration);
                    } else {
                        Log.w("SequentialDrawableDec", "cannot find drawable " + name + '_' + i8);
                    }
                } else {
                    i3 = i4;
                    String name2 = options.getName();
                    int frames2 = options.getFrames();
                    int duration2 = options.getDuration();
                    boolean z = options.mIsReverse;
                    Resources resources2 = contextUpdateDisplayConfiguration.getResources();
                    String packageName2 = contextUpdateDisplayConfiguration.getPackageName();
                    int i9 = z ? frames2 - 1 : i5;
                    int i10 = z ? -1 : i3;
                    int i11 = i9;
                    while (i11 < frames2 && i11 >= 0) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(name2);
                        Context context2 = contextUpdateDisplayConfiguration;
                        sb2.append('_');
                        sb2.append(i11);
                        int identifier2 = resources2.getIdentifier(sb2.toString(), PresentationLockIconView.DRAWABLE_DEF_TYPE, packageName2);
                        if (identifier2 > 0) {
                            SequentialDrawableDecorator.SequentialDrawableItem sequentialDrawableItem2 = sequentialDrawableDecorator.new SequentialDrawableItem(identifier2);
                            sequentialDrawableDecorator.mItems.add(sequentialDrawableItem2);
                            sequentialDrawableDecorator.mAnimationDrawable.addFrame(sequentialDrawableItem2, duration2);
                        } else {
                            Log.w("SequentialDrawableDec", "cannot find drawable " + name2 + '_' + i11);
                        }
                        i11 += i10;
                        contextUpdateDisplayConfiguration = context2;
                    }
                }
                i7++;
                contextUpdateDisplayConfiguration = contextUpdateDisplayConfiguration;
                i4 = i3;
                i5 = 0;
            }
            if (sequentialDrawableDecorator.mItems.size() > 0 && sequentialDrawableDecorator.mItems.get(0) != null) {
                SequentialDrawableDecorator.SequentialDrawableItem sequentialDrawableItem3 = (SequentialDrawableDecorator.SequentialDrawableItem) sequentialDrawableDecorator.mItems.get(0);
                if (sequentialDrawableItem3.mBitmap == null) {
                    sequentialDrawableItem3.mBitmap = BitmapFactory.decodeResource(SequentialDrawableDecorator.this.mContext.getResources(), sequentialDrawableItem3.mResId);
                }
                Bitmap bitmap = sequentialDrawableItem3.mBitmap;
                if (bitmap != null) {
                    SequentialDrawableDecorator.this.mFirstBitmapWidth = bitmap.getWidth();
                    SequentialDrawableDecorator.this.mFirstBitmapHeight = sequentialDrawableItem3.mBitmap.getHeight();
                }
            }
        }
        oplusAnimationDrawable.mDecorator = sequentialDrawableDecorator;
        return oplusAnimationDrawable;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x021d A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.oplus.systemui.keyguard.view.OplusAnimationDrawable.Options getColorAnimationDrawableOptions(android.content.Context r7, int r8, boolean r9) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 606
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.biometrics.face.anim.FaceAnimationSet.getColorAnimationDrawableOptions(android.content.Context, int, boolean):com.oplus.systemui.keyguard.view.OplusAnimationDrawable$Options");
    }
}
