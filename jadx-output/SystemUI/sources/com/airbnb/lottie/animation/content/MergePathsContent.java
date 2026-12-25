package com.airbnb.lottie.animation.content;

import android.graphics.Path;
import com.airbnb.lottie.model.content.MergePaths;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MergePathsContent implements PathContent, GreedyContent {
    public Path firstPath;
    public MergePaths mergePaths;
    public String name;
    public Path path;
    public List pathContents;
    public Path remainderPath;

    @Override // com.airbnb.lottie.animation.content.GreedyContent
    public final void absorbContent(ListIterator listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            Content content = (Content) listIterator.previous();
            if (content instanceof PathContent) {
                this.pathContents.add((PathContent) content);
                listIterator.remove();
            }
        }
    }

    @Override // com.airbnb.lottie.animation.content.PathContent, com.airbnb.lottie.animation.content.Content, com.airbnb.lottie.animation.content.DrawingContent
    public String getName() {
        return this.name;
    }

    @Override // com.airbnb.lottie.animation.content.PathContent
    public Path getPath() {
        this.path.reset();
        MergePaths mergePaths = this.mergePaths;
        if (mergePaths.hidden) {
            return this.path;
        }
        int iOrdinal = mergePaths.getMode().ordinal();
        if (iOrdinal == 0) {
            for (int i = 0; i < ((ArrayList) this.pathContents).size(); i++) {
                this.path.addPath(((PathContent) ((ArrayList) this.pathContents).get(i)).getPath());
            }
        } else if (iOrdinal == 1) {
            opFirstPathWithRest(Path.Op.UNION);
        } else if (iOrdinal == 2) {
            opFirstPathWithRest(Path.Op.REVERSE_DIFFERENCE);
        } else if (iOrdinal == 3) {
            opFirstPathWithRest(Path.Op.INTERSECT);
        } else if (iOrdinal == 4) {
            opFirstPathWithRest(Path.Op.XOR);
        }
        return this.path;
    }

    public final void opFirstPathWithRest(Path.Op op) {
        List list;
        this.remainderPath.reset();
        this.firstPath.reset();
        int size = ((ArrayList) this.pathContents).size() - 1;
        while (true) {
            list = this.pathContents;
            if (size < 1) {
                break;
            }
            PathContent pathContent = (PathContent) ((ArrayList) list).get(size);
            if (pathContent instanceof ContentGroup) {
                ContentGroup contentGroup = (ContentGroup) pathContent;
                List<PathContent> pathList = contentGroup.getPathList();
                for (int size2 = pathList.size() - 1; size2 >= 0; size2--) {
                    Path path = pathList.get(size2).getPath();
                    path.transform(contentGroup.getTransformationMatrix());
                    this.remainderPath.addPath(path);
                }
            } else {
                this.remainderPath.addPath(pathContent.getPath());
            }
            size--;
        }
        PathContent pathContent2 = (PathContent) ((ArrayList) list).get(0);
        if (pathContent2 instanceof ContentGroup) {
            ContentGroup contentGroup2 = (ContentGroup) pathContent2;
            List<PathContent> pathList2 = contentGroup2.getPathList();
            for (int i = 0; i < pathList2.size(); i++) {
                Path path2 = pathList2.get(i).getPath();
                path2.transform(contentGroup2.getTransformationMatrix());
                this.firstPath.addPath(path2);
            }
        } else {
            this.firstPath.set(pathContent2.getPath());
        }
        this.path.op(this.firstPath, this.remainderPath, op);
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public final void setContents(List list, List list2) {
        for (int i = 0; i < ((ArrayList) this.pathContents).size(); i++) {
            ((PathContent) ((ArrayList) this.pathContents).get(i)).setContents(list, list2);
        }
    }
}
