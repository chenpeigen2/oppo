package com.oplus.systemui.keyguard.wallpaper.pictorial;

import android.content.Context;
import com.oplusos.systemui.keyguard.wallpaper.pictorial.PictorialPromptBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusPictorialPromptController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusPictorialControllerEx";
    private final Context mContext;
    private PictorialPromptBean mPictorialPromptMsg;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OplusPictorialPromptController(Context context) {
        this.mContext = context;
    }

    public final Context getMContext() {
        return this.mContext;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0099 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getPictorialPromptMsg(int r12) throws android.content.res.Resources.NotFoundException {
        /*
            r11 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            com.oplusos.systemui.keyguard.wallpaper.pictorial.PictorialPromptBean r1 = r11.mPictorialPromptMsg
            r2 = 2131953965(0x7f13092d, float:1.9544416E38)
            r3 = 2131953967(0x7f13092f, float:1.954442E38)
            r4 = 2131953956(0x7f130924, float:1.9544398E38)
            r5 = 2131953958(0x7f130926, float:1.9544402E38)
            r6 = 0
            r7 = 0
            if (r1 == 0) goto L46
            int r8 = r1.getType()
            if (r8 != 0) goto L46
            if (r12 != r5) goto L23
            r7 = 2131953887(0x7f1308df, float:1.9544258E38)
            goto L34
        L23:
            if (r12 != r4) goto L29
            r7 = 2131953884(0x7f1308dc, float:1.9544252E38)
            goto L34
        L29:
            if (r12 != r3) goto L2f
            r7 = 2131953890(0x7f1308e2, float:1.9544264E38)
            goto L34
        L2f:
            if (r12 != r2) goto L34
            r7 = 2131953893(0x7f1308e5, float:1.954427E38)
        L34:
            if (r7 != 0) goto L37
            return r6
        L37:
            android.content.Context r11 = r11.mContext
            android.content.res.Resources r11 = r11.getResources()
            java.lang.String r11 = r11.getString(r7)
            r0.append(r11)
            goto Lc5
        L46:
            if (r1 == 0) goto L51
            int r8 = r1.getType()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            goto L52
        L51:
            r8 = r6
        L52:
            r9 = 1
            if (r8 != 0) goto L56
            goto L76
        L56:
            int r10 = r8.intValue()
            if (r10 != r9) goto L76
            if (r12 != r5) goto L62
            r12 = 2131953888(0x7f1308e0, float:1.954426E38)
            goto L97
        L62:
            if (r12 != r4) goto L68
            r12 = 2131953885(0x7f1308dd, float:1.9544254E38)
            goto L97
        L68:
            if (r12 != r3) goto L6e
            r12 = 2131953891(0x7f1308e3, float:1.9544266E38)
            goto L97
        L6e:
            if (r12 != r2) goto L74
            r12 = 2131953894(0x7f1308e6, float:1.9544272E38)
            goto L97
        L74:
            r12 = r7
            goto L97
        L76:
            if (r8 != 0) goto L79
            goto L74
        L79:
            int r8 = r8.intValue()
            r10 = 2
            if (r8 != r10) goto L74
            if (r12 != r5) goto L86
            r12 = 2131953886(0x7f1308de, float:1.9544256E38)
            goto L97
        L86:
            if (r12 != r4) goto L8c
            r12 = 2131953883(0x7f1308db, float:1.954425E38)
            goto L97
        L8c:
            if (r12 != r3) goto L92
            r12 = 2131953889(0x7f1308e1, float:1.9544262E38)
            goto L97
        L92:
            if (r12 != r2) goto L74
            r12 = 2131953892(0x7f1308e4, float:1.9544268E38)
        L97:
            if (r12 != 0) goto L9a
            return r6
        L9a:
            android.content.Context r11 = r11.mContext
            android.content.res.Resources r11 = r11.getResources()
            java.lang.String r11 = r11.getString(r12)
            if (r1 == 0) goto Lb4
            java.util.List r12 = r1.getFormatArgs()
            if (r12 == 0) goto Lb4
            java.lang.Object r12 = r12.get(r7)
            java.lang.String r12 = (java.lang.String) r12
            if (r12 != 0) goto Lb6
        Lb4:
            java.lang.String r12 = ""
        Lb6:
            java.lang.Object[] r12 = new java.lang.Object[]{r12}
            java.lang.Object[] r12 = java.util.Arrays.copyOf(r12, r9)
            java.lang.String r11 = java.lang.String.format(r11, r12)
            r0.append(r11)
        Lc5:
            java.lang.String r11 = r0.toString()
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.wallpaper.pictorial.OplusPictorialPromptController.getPictorialPromptMsg(int):java.lang.String");
    }

    public final void parseRequestDismissKeyguardMsg(Integer num, String[] strArr) {
        List arrayList;
        int iIntValue = num != null ? num.intValue() : 0;
        if (strArr == null || (arrayList = ArraysKt___ArraysKt.toMutableList(strArr)) == null) {
            arrayList = new ArrayList();
        }
        this.mPictorialPromptMsg = new PictorialPromptBean(iIntValue, arrayList);
    }

    public final void removePictorialPromptMsg() {
        this.mPictorialPromptMsg = null;
    }
}
