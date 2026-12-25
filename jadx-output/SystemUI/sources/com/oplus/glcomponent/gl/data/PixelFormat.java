package com.oplus.glcomponent.gl.data;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PixelFormat {
    private final int mBitsPerPixel;
    private final int mFormat;
    private final int mInternalFormat;
    private final int mType;
    public static final Companion Companion = new Companion(null);
    private static final PixelFormat UNDEFINED = new PixelFormat(-1, -1, -1, -1);
    private static final PixelFormat RGBA_4444 = new PixelFormat(6408, 6408, 32819, 16);
    private static final PixelFormat RGBA_5551 = new PixelFormat(6407, 6408, 32820, 16);
    private static final PixelFormat RGBA_8888 = new PixelFormat(6408, 6408, 5121, 32);
    private static final PixelFormat RGB_565 = new PixelFormat(6407, 6407, 33635, 16);
    private static final PixelFormat A_8 = new PixelFormat(6406, 6406, 5121, 8);
    private static final PixelFormat L_8 = new PixelFormat(6409, 6409, 5121, 8);
    private static final PixelFormat LA_88 = new PixelFormat(6410, 6410, 5121, 16);
    private static final PixelFormat R_F32 = new PixelFormat(33326, 6403, 5126, 32);
    private static final PixelFormat RG_F32 = new PixelFormat(33328, 33319, 5126, 64);
    private static final PixelFormat RGB_F32 = new PixelFormat(34837, 6407, 5126, 96);
    private static final PixelFormat RGBA_F32 = new PixelFormat(34836, 6408, 5126, 128);
    private static final PixelFormat R_F16 = new PixelFormat(33325, 6403, 5131, 16);
    private static final PixelFormat RG_F16 = new PixelFormat(33327, 33319, 5131, 32);
    private static final PixelFormat RGB_F16 = new PixelFormat(34843, 6407, 5131, 48);
    private static final PixelFormat RGBA_F16 = new PixelFormat(34842, 6408, 5131, 64);
    private static final PixelFormat R_B8 = new PixelFormat(33321, 6403, 5121, 8);
    private static final PixelFormat RG_B8 = new PixelFormat(33323, 33319, 5121, 16);
    private static final PixelFormat RGB_B8 = new PixelFormat(32849, 6407, 5121, 24);
    private static final PixelFormat RGBA_B8 = new PixelFormat(32856, 6408, 5121, 32);

    public PixelFormat(int i, int i2, int i3, int i4) {
        this.mInternalFormat = i;
        this.mFormat = i2;
        this.mType = i3;
        this.mBitsPerPixel = i4;
    }

    public final int bitsPerPixel() {
        return this.mBitsPerPixel;
    }

    public boolean equals(Object obj) {
        if (obj instanceof PixelFormat) {
            PixelFormat pixelFormat = (PixelFormat) obj;
            if (this.mInternalFormat == pixelFormat.internalFormat() && this.mFormat == pixelFormat.format() && this.mType == pixelFormat.type() && this.mBitsPerPixel == pixelFormat.bitsPerPixel()) {
                return true;
            }
        }
        return false;
    }

    public final int format() {
        return this.mFormat;
    }

    public final int internalFormat() {
        return this.mInternalFormat;
    }

    public final int type() {
        return this.mType;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PixelFormat getA_8() {
            return PixelFormat.A_8;
        }

        public final PixelFormat getLA_88() {
            return PixelFormat.LA_88;
        }

        public final PixelFormat getL_8() {
            return PixelFormat.L_8;
        }

        public final PixelFormat getRGBA_4444() {
            return PixelFormat.RGBA_4444;
        }

        public final PixelFormat getRGBA_5551() {
            return PixelFormat.RGBA_5551;
        }

        public final PixelFormat getRGBA_8888() {
            return PixelFormat.RGBA_8888;
        }

        public final PixelFormat getRGBA_B8() {
            return PixelFormat.RGBA_B8;
        }

        public final PixelFormat getRGBA_F16() {
            return PixelFormat.RGBA_F16;
        }

        public final PixelFormat getRGBA_F32() {
            return PixelFormat.RGBA_F32;
        }

        public final PixelFormat getRGB_565() {
            return PixelFormat.RGB_565;
        }

        public final PixelFormat getRGB_B8() {
            return PixelFormat.RGB_B8;
        }

        public final PixelFormat getRGB_F16() {
            return PixelFormat.RGB_F16;
        }

        public final PixelFormat getRGB_F32() {
            return PixelFormat.RGB_F32;
        }

        public final PixelFormat getRG_B8() {
            return PixelFormat.RG_B8;
        }

        public final PixelFormat getRG_F16() {
            return PixelFormat.RG_F16;
        }

        public final PixelFormat getRG_F32() {
            return PixelFormat.RG_F32;
        }

        public final PixelFormat getR_B8() {
            return PixelFormat.R_B8;
        }

        public final PixelFormat getR_F16() {
            return PixelFormat.R_F16;
        }

        public final PixelFormat getR_F32() {
            return PixelFormat.R_F32;
        }

        public final PixelFormat getUNDEFINED() {
            return PixelFormat.UNDEFINED;
        }

        private Companion() {
        }
    }
}
