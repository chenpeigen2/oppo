package androidx.emoji2.text;

import android.annotation.SuppressLint;
import android.graphics.Typeface;
import androidx.emoji2.text.flatbuffer.MetadataItem;
import androidx.emoji2.text.flatbuffer.MetadataList;
import java.nio.ByteBuffer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TypefaceEmojiRasterizer {
    public static final ThreadLocal sMetadataItem = new ThreadLocal();
    public volatile int mCache;
    public int mIndex;
    public MetadataRepo mMetadataRepo;

    private MetadataItem getMetadataItem() {
        ThreadLocal threadLocal = sMetadataItem;
        MetadataItem metadataItem = (MetadataItem) threadLocal.get();
        if (metadataItem == null) {
            metadataItem = new MetadataItem();
            threadLocal.set(metadataItem);
        }
        MetadataList metadataList = this.mMetadataRepo.getMetadataList();
        int i = this.mIndex;
        int i__offset = metadataList.__offset(6);
        if (i__offset != 0) {
            int i2 = i__offset + metadataList.bb_pos;
            int i3 = (i * 4) + metadataList.bb.getInt(i2) + i2 + 4;
            int i4 = metadataList.bb.getInt(i3) + i3;
            ByteBuffer byteBuffer = metadataList.bb;
            metadataItem.bb = byteBuffer;
            if (byteBuffer != null) {
                metadataItem.bb_pos = i4;
                int i5 = i4 - byteBuffer.getInt(i4);
                metadataItem.vtable_start = i5;
                metadataItem.vtable_size = metadataItem.bb.getShort(i5);
                return metadataItem;
            }
            metadataItem.bb_pos = 0;
            metadataItem.vtable_start = 0;
            metadataItem.vtable_size = 0;
        }
        return metadataItem;
    }

    public final int getCodepointAt(int i) {
        MetadataItem metadataItem = getMetadataItem();
        int i__offset = metadataItem.__offset(16);
        if (i__offset == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = metadataItem.bb;
        int i2 = i__offset + metadataItem.bb_pos;
        return byteBuffer.getInt((i * 4) + byteBuffer.getInt(i2) + i2 + 4);
    }

    public int getCodepointsLength() {
        MetadataItem metadataItem = getMetadataItem();
        int i__offset = metadataItem.__offset(16);
        if (i__offset == 0) {
            return 0;
        }
        int i = i__offset + metadataItem.bb_pos;
        return metadataItem.bb.getInt(metadataItem.bb.getInt(i) + i);
    }

    public short getCompatAdded() {
        MetadataItem metadataItem = getMetadataItem();
        int i__offset = metadataItem.__offset(10);
        if (i__offset != 0) {
            return metadataItem.bb.getShort(i__offset + metadataItem.bb_pos);
        }
        return (short) 0;
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public int getHasGlyph() {
        return this.mCache & 3;
    }

    public int getHeight() {
        MetadataItem metadataItem = getMetadataItem();
        int i__offset = metadataItem.__offset(14);
        if (i__offset != 0) {
            return metadataItem.bb.getShort(i__offset + metadataItem.bb_pos);
        }
        return 0;
    }

    public int getId() {
        MetadataItem metadataItem = getMetadataItem();
        int i__offset = metadataItem.__offset(4);
        if (i__offset != 0) {
            return metadataItem.bb.getInt(i__offset + metadataItem.bb_pos);
        }
        return 0;
    }

    public short getSdkAdded() {
        MetadataItem metadataItem = getMetadataItem();
        int i__offset = metadataItem.__offset(8);
        if (i__offset != 0) {
            return metadataItem.bb.getShort(i__offset + metadataItem.bb_pos);
        }
        return (short) 0;
    }

    public Typeface getTypeface() {
        return this.mMetadataRepo.getTypeface();
    }

    public int getWidth() {
        MetadataItem metadataItem = getMetadataItem();
        int i__offset = metadataItem.__offset(12);
        if (i__offset != 0) {
            return metadataItem.bb.getShort(i__offset + metadataItem.bb_pos);
        }
        return 0;
    }

    public final boolean isDefaultEmoji() {
        MetadataItem metadataItem = getMetadataItem();
        int i__offset = metadataItem.__offset(6);
        return (i__offset == 0 || metadataItem.bb.get(i__offset + metadataItem.bb_pos) == 0) ? false : true;
    }

    public void setExclusion(boolean z) {
        int hasGlyph = getHasGlyph();
        if (z) {
            this.mCache = hasGlyph | 4;
        } else {
            this.mCache = hasGlyph;
        }
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public void setHasGlyph(boolean z) {
        int i = this.mCache & 4;
        this.mCache = z ? i | 2 : i | 1;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        sb.append(Integer.toHexString(getId()));
        sb.append(", codepoints:");
        int codepointsLength = getCodepointsLength();
        for (int i = 0; i < codepointsLength; i++) {
            sb.append(Integer.toHexString(getCodepointAt(i)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
