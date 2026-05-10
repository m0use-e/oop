package lab2.functions;

public class TabulatedFunction {
    private double leftX, rightX;
    private int pointsCount, quantity;
    private FunctionPoint points[];

    public TabulatedFunction(double leftX, double rightX, int pointsCount) {
        this.leftX = leftX;
        this.rightX = rightX;
        this.pointsCount = pointsCount;
        quantity = pointsCount + 10;
        this.points = new FunctionPoint[quantity];

        double step = (rightX - leftX) / (pointsCount - 1);
        for (int i = 0; i < pointsCount; i++) {
            FunctionPoint point = new FunctionPoint(leftX + i * step, 0);
            points[i] = point;
        }
    }

    public TabulatedFunction(double leftX, double rightX, double[] values) {
        this.leftX = leftX;
        this.rightX = rightX;
        this.pointsCount = values.length;
        quantity = pointsCount + 10;
        this.points = new FunctionPoint[quantity];

        double step = (rightX - leftX) / (pointsCount - 1);
        for (int i = 0; i < pointsCount; i++) {
            FunctionPoint point = new FunctionPoint(leftX + i * step, values[i]);
            points[i] = point;
        }
    }

    public double getLeftDomainBorder() { return points[0].getX(); }
    public double getRightDomainBorder() { return points[pointsCount - 1].getX(); }

    public double getFunctionValue(double x) {
        if (x >= leftX && x <= rightX) {
            for (int i = 0; i < pointsCount - 1; i++) {
                FunctionPoint p1 = points[i];
                FunctionPoint p2 = points[i + 1];
                if (x >= p1.getX() && x <= p2.getX()) {
                    double t = (x - p1.getX()) / (p2.getX() - p1.getX());
                    return p1.getY() + t * (p2.getY() - p1.getY());
                }
            }
        }
        return Double.NaN;
    }


    public int getPointsCount() { return pointsCount; }
    public FunctionPoint getPoint(int index) { return new FunctionPoint(points[index]); }

    public void setPoint(int index, FunctionPoint point) {
        if (index < 0 || index > pointsCount) return;

        double newX = point.getX();
        if (index > 0 && newX < points[index-1].getX()) return;
        if (index < pointsCount - 1 && newX > points[index + 1].getX()) return;
        points[index] = new FunctionPoint(point);
    }

    public double getPointX(int index) { return points[index].getX(); }
    public double getPointY(int index) { return points[index].getY(); }

    public void setPointX(int index, double x) {
        if (index < 0 || index >= pointsCount) return;
        if (index > 0 && x< points[index - 1].getX()) return;
        if (index < pointsCount - 1 && x > points[index + 1].getX()) return;
        points[index] = new FunctionPoint(x, points[index].getY());
    }

    public void setPointY(int index, double y) {
        if (index < 0 || index >= pointsCount) return;
        points[index] = new FunctionPoint(points[index].getX(), y);
    }

    public void deletePoint(int index) {
        if (index < 0 || index >= pointsCount) return;

        System.arraycopy(points, index + 1, points, index, pointsCount - index - 1);
        points[pointsCount - 1] = null;
        pointsCount--;
    }

    public void addPoint(FunctionPoint point) {
        FunctionPoint newPoint = new FunctionPoint(point);

        int position = 0;
        while (position < pointsCount && points[position].getX() < newPoint.getX()) {
            position++;
        }

        if (position < pointsCount && points[position].getX() == newPoint.getX()) {
            points[position].setY(newPoint.getY());
            return;
        }

        if (pointsCount == points.length) {
            FunctionPoint[] newArray = new FunctionPoint[points.length + 1];
            System.arraycopy(points, 0, newArray, 0, pointsCount);
            points = newArray;
        }
        if (position < pointsCount) { System.arraycopy(points, position, points, position + 1, pointsCount - position); }

        points[position] = newPoint;
        pointsCount++;
    }
}