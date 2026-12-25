package okio;

import java.util.ArrayList;
import java.util.List;
import java.util.RandomAccess;
import kotlin.collections.AbstractList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class Options extends AbstractList implements RandomAccess {
    public static final Companion Companion = new Companion();
    private final ByteString[] byteStrings;
    private final int[] trie;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public static void buildTrieRecursive(long j, Buffer buffer, int i, List list, int i2, int i3, List list2) {
            int i4;
            int i5;
            long j2;
            long j3;
            int i6;
            int i7 = i;
            List list3 = list;
            if (i2 >= i3) {
                Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
                return;
            }
            for (int i8 = i2; i8 < i3; i8++) {
                if (((ByteString) list3.get(i8)).getSize$external__okio__android_common__okio_lib() < i7) {
                    Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
                    return;
                }
            }
            ByteString byteString = (ByteString) list.get(i2);
            ByteString byteString2 = (ByteString) list3.get(i3 - 1);
            char c = 65535;
            if (i7 == byteString.getSize$external__okio__android_common__okio_lib()) {
                int iIntValue = ((Number) ((ArrayList) list2).get(i2)).intValue();
                int i9 = i2 + 1;
                ByteString byteString3 = (ByteString) list3.get(i9);
                i4 = i9;
                i5 = iIntValue;
                byteString = byteString3;
            } else {
                i4 = i2;
                i5 = -1;
            }
            long j4 = 4;
            if (byteString.internalGet$external__okio__android_common__okio_lib(i7) == byteString2.internalGet$external__okio__android_common__okio_lib(i7)) {
                int iMin = Math.min(byteString.getSize$external__okio__android_common__okio_lib(), byteString2.getSize$external__okio__android_common__okio_lib());
                int i10 = 0;
                int i11 = i7;
                while (true) {
                    char c2 = c;
                    if (i11 >= iMin) {
                        j2 = j4;
                        break;
                    }
                    j2 = j4;
                    if (byteString.internalGet$external__okio__android_common__okio_lib(i11) != byteString2.internalGet$external__okio__android_common__okio_lib(i11)) {
                        break;
                    }
                    i10++;
                    i11++;
                    c = c2;
                    j4 = j2;
                }
                long j5 = (buffer.size / j2) + j + 2 + i10 + 1;
                buffer.writeInt(-i10);
                buffer.writeInt(i5);
                int i12 = i7 + i10;
                while (i7 < i12) {
                    buffer.writeInt(byteString.internalGet$external__okio__android_common__okio_lib(i7) & 255);
                    i7++;
                }
                if (i4 + 1 == i3) {
                    if (i12 == ((ByteString) list3.get(i4)).getSize$external__okio__android_common__okio_lib()) {
                        buffer.writeInt(((Number) ((ArrayList) list2).get(i4)).intValue());
                        return;
                    } else {
                        Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
                        return;
                    }
                }
                Buffer buffer2 = new Buffer();
                buffer.writeInt(((int) ((buffer2.size / j2) + j5)) * (-1));
                buildTrieRecursive(j5, buffer2, i12, list3, i4, i3, list2);
                buffer.writeAll(buffer2);
                return;
            }
            int i13 = 1;
            for (int i14 = i4 + 1; i14 < i3; i14++) {
                if (((ByteString) list3.get(i14 - 1)).internalGet$external__okio__android_common__okio_lib(i7) != ((ByteString) list3.get(i14)).internalGet$external__okio__android_common__okio_lib(i7)) {
                    i13++;
                }
            }
            long j6 = (buffer.size / 4) + j + 2 + (i13 * 2);
            buffer.writeInt(i13);
            buffer.writeInt(i5);
            for (int i15 = i4; i15 < i3; i15++) {
                int iInternalGet$external__okio__android_common__okio_lib = ((ByteString) list3.get(i15)).internalGet$external__okio__android_common__okio_lib(i7);
                if (i15 == i4 || iInternalGet$external__okio__android_common__okio_lib != ((ByteString) list3.get(i15 - 1)).internalGet$external__okio__android_common__okio_lib(i7)) {
                    buffer.writeInt(iInternalGet$external__okio__android_common__okio_lib & 255);
                }
            }
            Buffer buffer3 = new Buffer();
            while (i4 < i3) {
                byte bInternalGet$external__okio__android_common__okio_lib = ((ByteString) list3.get(i4)).internalGet$external__okio__android_common__okio_lib(i7);
                int i16 = i4 + 1;
                int i17 = i16;
                while (true) {
                    if (i17 >= i3) {
                        i17 = i3;
                        break;
                    } else if (bInternalGet$external__okio__android_common__okio_lib != ((ByteString) list3.get(i17)).internalGet$external__okio__android_common__okio_lib(i7)) {
                        break;
                    } else {
                        i17++;
                    }
                }
                if (i16 == i17 && i7 + 1 == ((ByteString) list3.get(i4)).getSize$external__okio__android_common__okio_lib()) {
                    buffer.writeInt(((Number) ((ArrayList) list2).get(i4)).intValue());
                    j3 = j6;
                    i6 = i17;
                } else {
                    buffer.writeInt(((int) ((buffer3.size / 4) + j6)) * (-1));
                    j3 = j6;
                    i6 = i17;
                    buildTrieRecursive(j3, buffer3, i7 + 1, list, i4, i6, list2);
                    list3 = list;
                }
                i4 = i6;
                j6 = j3;
            }
            buffer.writeAll(buffer3);
        }

        /* JADX WARN: Code restructure failed: missing block: B:43:0x00af, code lost:
        
            continue;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final okio.Options of(okio.ByteString... r11) {
            /*
                r10 = this;
                int r10 = r11.length
                r0 = -1
                r1 = 0
                if (r10 != 0) goto L11
                okio.Options r10 = new okio.Options
                okio.ByteString[] r11 = new okio.ByteString[r1]
                int[] r0 = new int[]{r1, r0}
                r10.<init>(r11, r0)
                return r10
            L11:
                java.util.List r6 = kotlin.collections.ArraysKt___ArraysKt.toMutableList(r11)
                kotlin.collections.CollectionsKt__MutableCollectionsJVMKt.sort(r6)
                int r10 = r6.size()
                java.util.ArrayList r9 = new java.util.ArrayList
                r9.<init>(r10)
                r2 = r1
            L22:
                if (r2 >= r10) goto L2e
                java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
                r9.add(r3)
                int r2 = r2 + 1
                goto L22
            L2e:
                int r10 = r11.length
                r0 = r1
                r2 = r0
            L31:
                if (r0 >= r10) goto L4a
                r3 = r11[r0]
                int r4 = r2 + 1
                int r5 = r6.size()
                int r3 = kotlin.collections.CollectionsKt__CollectionsKt.binarySearch(r6, r3, r1, r5)
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                r9.set(r3, r2)
                int r0 = r0 + 1
                r2 = r4
                goto L31
            L4a:
                java.lang.Object r10 = r6.get(r1)
                okio.ByteString r10 = (okio.ByteString) r10
                int r10 = r10.getSize$external__okio__android_common__okio_lib()
                r0 = 0
                if (r10 <= 0) goto Le1
                r10 = r1
            L58:
                int r2 = r6.size()
                if (r10 >= r2) goto Lb1
                java.lang.Object r2 = r6.get(r10)
                okio.ByteString r2 = (okio.ByteString) r2
                int r3 = r10 + 1
                r4 = r3
            L67:
                int r5 = r6.size()
                if (r4 >= r5) goto Laf
                java.lang.Object r5 = r6.get(r4)
                okio.ByteString r5 = (okio.ByteString) r5
                boolean r7 = r5.startsWith(r2)
                if (r7 == 0) goto Laf
                int r7 = r5.getSize$external__okio__android_common__okio_lib()
                int r8 = r2.getSize$external__okio__android_common__okio_lib()
                if (r7 == r8) goto La9
                java.lang.Object r5 = r9.get(r4)
                java.lang.Number r5 = (java.lang.Number) r5
                int r5 = r5.intValue()
                java.lang.Object r7 = r9.get(r10)
                java.lang.Number r7 = (java.lang.Number) r7
                int r7 = r7.intValue()
                if (r5 <= r7) goto La6
                r6.remove(r4)
                java.lang.Object r5 = r9.remove(r4)
                java.lang.Number r5 = (java.lang.Number) r5
                r5.intValue()
                goto L67
            La6:
                int r4 = r4 + 1
                goto L67
            La9:
                java.lang.String r10 = "duplicate option: "
                okio.Path$$ExternalSyntheticBUOutline0.m(r5, r10)
                return r0
            Laf:
                r10 = r3
                goto L58
            Lb1:
                okio.Buffer r4 = new okio.Buffer
                r4.<init>()
                r7 = 0
                int r8 = r6.size()
                r2 = 0
                r5 = 0
                buildTrieRecursive(r2, r4, r5, r6, r7, r8, r9)
                long r2 = r4.size
                r5 = 4
                long r2 = r2 / r5
                int r10 = (int) r2
                int[] r0 = new int[r10]
            Lc9:
                if (r1 >= r10) goto Ld4
                int r2 = r4.readInt()
                r0[r1] = r2
                int r1 = r1 + 1
                goto Lc9
            Ld4:
                okio.Options r10 = new okio.Options
                int r1 = r11.length
                java.lang.Object[] r11 = java.util.Arrays.copyOf(r11, r1)
                okio.ByteString[] r11 = (okio.ByteString[]) r11
                r10.<init>(r11, r0)
                return r10
            Le1:
                java.lang.String r10 = "the empty byte string is not a supported option"
                okio.Path$$ExternalSyntheticBUOutline0.m(r10)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: okio.Options.Companion.of(okio.ByteString[]):okio.Options");
        }
    }

    public Options(ByteString[] byteStringArr, int[] iArr) {
        this.byteStrings = byteStringArr;
        this.trie = iArr;
    }

    public static final Options of(ByteString... byteStringArr) {
        return Companion.of(byteStringArr);
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof ByteString) {
            return super.contains((ByteString) obj);
        }
        return false;
    }

    public final ByteString[] getByteStrings$external__okio__android_common__okio_lib() {
        return this.byteStrings;
    }

    @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
    public int getSize() {
        return this.byteStrings.length;
    }

    public final int[] getTrie$external__okio__android_common__okio_lib() {
        return this.trie;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof ByteString) {
            return super.indexOf((ByteString) obj);
        }
        return -1;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof ByteString) {
            return super.lastIndexOf((ByteString) obj);
        }
        return -1;
    }

    @Override // java.util.List
    public ByteString get(int i) {
        return this.byteStrings[i];
    }
}
