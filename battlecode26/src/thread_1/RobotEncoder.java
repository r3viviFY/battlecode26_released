package thread_1;
            class RobotEncoder{
                static final double RobotEncoder_0_w_0 = -0.6254327786870163;static final double RobotEncoder_0_w_1 = 0.2105784746406077;static final double RobotEncoder_0_w_2 = -0.08221866849769494;static final double RobotEncoder_0_w_3 = -0.26337085893546086;static final double RobotEncoder_0_w_4 = -0.5596808152251617;static final double RobotEncoder_0_w_5 = -0.9791819244669765;static final double RobotEncoder_0_w_6 = -0.7250162812431229;static final double RobotEncoder_0_w_7 = 0.5908372469062335;static final double RobotEncoder_0_b_0 = -0.35572216635472886;static double RES276_0;
                // Flatten our input matrix as the input
                public static void activate(double RobotEncoder_input_0,double RobotEncoder_input_1,double RobotEncoder_input_2,double RobotEncoder_input_3,double RobotEncoder_input_4,double RobotEncoder_input_5,double RobotEncoder_input_6,double RobotEncoder_input_7){
                    // The compiled expression
                    double RES275_0 = (RobotEncoder_input_0 * RobotEncoder.RobotEncoder_0_w_0)+(RobotEncoder_input_1 * RobotEncoder.RobotEncoder_0_w_1)+(RobotEncoder_input_2 * RobotEncoder.RobotEncoder_0_w_2)+(RobotEncoder_input_3 * RobotEncoder.RobotEncoder_0_w_3)+(RobotEncoder_input_4 * RobotEncoder.RobotEncoder_0_w_4)+(RobotEncoder_input_5 * RobotEncoder.RobotEncoder_0_w_5)+(RobotEncoder_input_6 * RobotEncoder.RobotEncoder_0_w_6)+(RobotEncoder_input_7 * RobotEncoder.RobotEncoder_0_w_7);RobotEncoder.RES276_0 = RES275_0 + RobotEncoder.RobotEncoder_0_b_0;RobotEncoder.RES276_0 = Math.tanh(RobotEncoder.RES276_0);
                };
            }
            