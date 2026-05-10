package lab4;

public class ArrayTabulatedFunction implements TabulatedFunction {
    private double leftX, rightX;
    private int pointsCount, quantity;
    private FunctionPoint[] points;

    public ArrayTabulatedFunction(double leftX, double rightX, int pointsCount) {
        if (leftX >= rightX) {
            throw new IllegalArgumentException("Left boarder must be less that right");
        }
        if (pointsCount < 2) {
            throw new IllegalArgumentException("Count of points must be more than two");
        }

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

    public ArrayTabulatedFunction(double leftX, double rightX, double[] values) {
        if (leftX >= rightX) {
            throw new IllegalArgumentException("Left  boarder must be less that right");
        }
        if (values.length < 2) {
            throw new IllegalArgumentException("Count of points must be more than two");
        }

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


    @Override
    public double getLeftDomainBorder() {
        return leftX;
    }

    @Override
    public double getRightDomainBorder() {
        return rightX;
    }

    @Override
    public int getPointsCount() {
        return pointsCount;
    }

    @Override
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

    @Override
    public FunctionPoint getPoint(int index) {
        if (index < 0 || index >= pointsCount) {
            throw new FunctionPointIndexOutOfBoundsException("Index out of range");
        }
        return new FunctionPoint(points[index]);
    }

    @Override
    public void setPoint(int index, FunctionPoint point) throws InappropriateFunctionPointException {
        if (index < 0 || index >= pointsCount) {
            throw new FunctionPointIndexOutOfBoundsException("Index out of range");
        }

        double newX = point.getX();
        if (index > 0 && newX <= points[index - 1].getX()) {
            throw new InappropriateFunctionPointException("New x must be larger than previous");
        }
        if (index < pointsCount - 1 && newX > points[index + 1].getX()) {
            throw new InappropriateFunctionPointException("New x must be less than previous");
        }
        points[index] = new FunctionPoint(point);
    }

    @Override
    public double getPointX(int index) {
        if (index < 0 || index >= pointsCount) {
            throw new FunctionPointIndexOutOfBoundsException("Index out of range");
        }
        return points[index].getX();
    }

    @Override
    public double getPointY(int index) {
        if (index < 0 || index >= pointsCount) {
            throw new FunctionPointIndexOutOfBoundsException("Index out of range");
        }
        return points[index].getY();
    }

    @Override
    public void setPointX(int index, double x) throws InappropriateFunctionPointException {
        if (index < 0 || index >= pointsCount) {
            throw new FunctionPointIndexOutOfBoundsException("Index out of range");
        }
        if (index > 0 && x < points[index - 1].getX()) {
            throw new InappropriateFunctionPointException("New x must be larger than previous");
        }
        if (index < pointsCount - 1 && x > points[index + 1].getX()) {
            throw new InappropriateFunctionPointException("New x must be less than previous");
        }
        points[index] = new FunctionPoint(x, points[index].getY());
    }

    @Override
    public void setPointY(int index, double y) {
        if (index < 0 || index >= pointsCount) {
            throw new FunctionPointIndexOutOfBoundsException("Index out of range");
        }
        points[index] = new FunctionPoint(points[index].getX(), y);
    }

    @Override
    public void deletePoint(int index) {
        if (index < 0 || index >= pointsCount) {
            throw new FunctionPointIndexOutOfBoundsException("Index out of range");
        }
        if (pointsCount < 3) {
            throw new IllegalArgumentException("I'ts impossible to delete point: min 2 points required");
        }

        System.arraycopy(points, index + 1, points, index, pointsCount - index - 1);
        points[pointsCount - 1] = null;
        pointsCount--;
    }

    @Override
    public void addPoint(FunctionPoint point) throws InappropriateFunctionPointException {
        if (point == null) throw new IllegalArgumentException("point in null");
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
        if (position < pointsCount) {
            System.arraycopy(points, position, points, position + 1, pointsCount - position);
        }

        points[position] = newPoint;
        pointsCount++;
    }
}