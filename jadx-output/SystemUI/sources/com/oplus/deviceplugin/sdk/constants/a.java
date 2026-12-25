package com.oplus.deviceplugin.sdk.constants;

import android.net.Uri;
import android.util.SparseArray;
import android.util.SparseIntArray;
import com.android.systemui.R;
import com.oplus.systemui.media.output.data.AppleOutputBluetoothDeviceIconProvider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class a {
    public static final Uri a = Uri.parse(AppleOutputBluetoothDeviceIconProvider.AUTHORITIES);
    public static final SparseIntArray b;
    public static final SparseIntArray c;
    public static final SparseArray d;
    public static final SparseIntArray e;
    public static final SparseArray f;
    public static final SparseIntArray g;
    public static final SparseArray h;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sparseIntArray.put(0, R.dimen.classic_qs_blur_tile_corner_radius_square);
        sparseIntArray.put(1, R.dimen.classic_qs_blur_tile_corner_radius_round_rect);
        sparseIntArray.put(2, R.dimen.classic_qs_blur_tile_corner_radius_circle);
        sparseIntArray.put(3, R.dimen.classic_qs_blur_tile_corner_radius_circle);
        sparseIntArray.put(4, R.dimen.classic_qs_blur_tile_corner_radius_semicircle);
        sparseIntArray.put(5, R.dimen.classic_qs_blur_tile_corner_radius_square);
        b = sparseIntArray;
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        sparseIntArray2.put(0, R.dimen.classic_qs_hl_tile_corner_radius_square);
        sparseIntArray2.put(1, R.dimen.classic_qs_hl_tile_corner_radius_round_rect);
        sparseIntArray2.put(2, R.dimen.classic_qs_hl_tile_corner_radius_circle);
        sparseIntArray2.put(3, R.dimen.classic_qs_hl_tile_corner_radius_circle);
        sparseIntArray2.put(4, R.dimen.classic_qs_hl_tile_corner_radius_semicircle);
        sparseIntArray2.put(5, R.dimen.classic_qs_hl_tile_corner_radius_square);
        c = sparseIntArray2;
        SparseArray sparseArray = new SparseArray();
        Float fValueOf = Float.valueOf(3.0f);
        sparseArray.put(0, fValueOf);
        sparseArray.put(1, fValueOf);
        sparseArray.put(2, fValueOf);
        sparseArray.put(3, fValueOf);
        sparseArray.put(4, fValueOf);
        sparseArray.put(5, fValueOf);
        d = sparseArray;
        SparseIntArray sparseIntArray3 = new SparseIntArray();
        sparseIntArray3.put(0, R.dimen.separate_card_corner_radius_square);
        sparseIntArray3.put(1, R.dimen.separate_card_corner_radius_round_rect);
        sparseIntArray3.put(2, R.dimen.separate_card_corner_radius_circle);
        sparseIntArray3.put(3, R.dimen.separate_card_corner_radius_circle);
        sparseIntArray3.put(4, R.dimen.separate_card_corner_radius_semicircle);
        sparseIntArray3.put(5, R.dimen.separate_card_corner_radius_square);
        e = sparseIntArray3;
        SparseArray sparseArray2 = new SparseArray();
        Float fValueOf2 = Float.valueOf(1.0f);
        sparseArray2.put(0, fValueOf2);
        sparseArray2.put(1, fValueOf2);
        sparseArray2.put(2, fValueOf2);
        sparseArray2.put(3, fValueOf2);
        sparseArray2.put(4, fValueOf2);
        sparseArray2.put(5, fValueOf2);
        f = sparseArray2;
        SparseIntArray sparseIntArray4 = new SparseIntArray();
        sparseIntArray4.put(0, R.dimen.oos_separate_card_corner_radius_square);
        sparseIntArray4.put(1, R.dimen.oos_separate_card_corner_radius_round_rect);
        sparseIntArray4.put(2, R.dimen.oos_separate_card_corner_radius_circle);
        sparseIntArray4.put(3, R.dimen.oos_separate_card_corner_radius_semicircle);
        g = sparseIntArray4;
        SparseArray sparseArray3 = new SparseArray();
        Float fValueOf3 = Float.valueOf(0.0f);
        sparseArray3.put(0, fValueOf3);
        sparseArray3.put(1, fValueOf3);
        sparseArray3.put(2, fValueOf3);
        sparseArray3.put(3, fValueOf3);
        h = sparseArray3;
    }
}
