import java.util.*;

class Asset {
    String name;
    double returnRate;
    double volatility;

    Asset(String name, double r, double v) {
        this.name = name;
        this.returnRate = r;
        this.volatility = v;
    }

    public String toString() {
        return name + ":" + returnRate;
    }
}

public class PortfolioReturnSorting {

    static void mergeSort(List<Asset> list) {
        if (list.size() <= 1) return;

        int mid = list.size() / 2;
        List<Asset> left = new ArrayList<>(list.subList(0, mid));
        List<Asset> right = new ArrayList<>(list.subList(mid, list.size()));

        mergeSort(left);
        mergeSort(right);

        merge(list, left, right);
    }

    static void merge(List<Asset> list, List<Asset> left, List<Asset> right) {
        int i = 0, j = 0, k = 0;

        while (i < left.size() && j < right.size()) {
            if (left.get(i).returnRate <= right.get(j).returnRate)
                list.set(k++, left.get(i++));
            else
                list.set(k++, right.get(j++));
        }

        while (i < left.size()) list.set(k++, left.get(i++));
        while (j < right.size()) list.set(k++, right.get(j++));
    }

    public static void main(String[] args) {
        List<Asset> assets = new ArrayList<>();
        assets.add(new Asset("AAPL", 12, 5));
        assets.add(new Asset("TSLA", 8, 7));
        assets.add(new Asset("GOOG", 15, 4));

        mergeSort(assets);
        System.out.println("Merge ASC: " + assets);
    }
}